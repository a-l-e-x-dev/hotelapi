package com.example.hotelapi.service;

import com.example.hotelapi.entity.Hotel;
import com.example.hotelapi.mapper.HotelMapper;
import com.example.hotelapi.repository.HotelRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private HotelMapper hotelMapper;

    @InjectMocks
    private HotelService hotelService;

    @Test
    void getHotelById_ShouldThrow404_WhenHotelNotFound() {
        when(hotelRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> hotelService.getHotelById(99L));

        assertTrue(exception.getMessage().contains("не найден"));
    }

    @Test
    void addAmenities_ShouldAddNewAmenitiesAndSave() {
        Hotel hotel = new Hotel();
        hotel.setId(1L);
        hotel.setAmenities(new ArrayList<>(List.of("WiFi")));

        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));

        hotelService.addAmenities(1L, List.of("Parking", "WiFi"));

        verify(hotelRepository, times(1)).save(hotel);
        assertEquals(2, hotel.getAmenities().size());
        assertTrue(hotel.getAmenities().containsAll(List.of("WiFi", "Parking")));
    }

    @Test
    void getHistogram_ShouldReturnMap_WhenValidParam() {
        List<Object[]> mockResult = List.of(
                new Object[]{"Minsk", 5L},
                new Object[]{"Brest", 2L}
        );
        when(hotelRepository.countHotelsByCity()).thenReturn(mockResult);

        Map<String, Long> histogram = hotelService.getHistogram("city");

        assertEquals(2, histogram.size());
        assertEquals(5L, histogram.get("Minsk"));
        assertEquals(2L, histogram.get("Brest"));
    }

    @Test
    void getHistogram_ShouldThrowException_WhenInvalidParam() {
        assertThrows(ResponseStatusException.class, () -> hotelService.getHistogram("invalid_param"));
    }
}