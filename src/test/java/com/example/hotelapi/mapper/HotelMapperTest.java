package com.example.hotelapi.mapper;

import com.example.hotelapi.dto.HotelCreateDto;
import com.example.hotelapi.dto.HotelShortDto;
import com.example.hotelapi.entity.Hotel;
import com.example.hotelapi.entity.embeddable.Address;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HotelMapperTest {

    private final HotelMapper mapper = new HotelMapper();

    @Test
    void toShortDto_ShouldFormatAddressCorrectly() {
        Hotel hotel = new Hotel();
        hotel.setId(1L);
        hotel.setName("Test Hotel");

        Address address = new Address();
        address.setHouseNumber("10");
        address.setStreet("Main St");
        address.setCity("Minsk");
        address.setCountry("Belarus");
        address.setPostCode("12345");
        hotel.setAddress(address);

        HotelShortDto dto = mapper.toShortDto(hotel);

        assertNotNull(dto);
        assertEquals("Test Hotel", dto.name());
        assertEquals("10 Main St, Minsk, 12345, Belarus", dto.address());
    }

    @Test
    void toEntity_ShouldMapCreateDtoToEntity() {
        HotelCreateDto.AddressDto addressDto = new HotelCreateDto.AddressDto("1", "Street", "City", "Country", "000");
        HotelCreateDto dto = new HotelCreateDto("New Hotel", "Desc", "Brand", addressDto, null, null);

        Hotel hotel = mapper.toEntity(dto);

        assertNotNull(hotel);
        assertEquals("New Hotel", hotel.getName());
        assertEquals("Brand", hotel.getBrand());
        assertNotNull(hotel.getAddress());
        assertEquals("City", hotel.getAddress().getCity());
    }
}