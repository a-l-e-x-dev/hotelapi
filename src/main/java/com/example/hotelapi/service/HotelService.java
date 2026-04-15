package com.example.hotelapi.service;

import com.example.hotelapi.dto.HotelCreateDto;
import com.example.hotelapi.dto.HotelDetailedDto;
import com.example.hotelapi.dto.HotelShortDto;
import com.example.hotelapi.entity.Hotel;
import com.example.hotelapi.mapper.HotelMapper;
import com.example.hotelapi.repository.HotelRepository;
import com.example.hotelapi.repository.specification.HotelSpecifications;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    public HotelService(HotelRepository hotelRepository, HotelMapper hotelMapper) {
        this.hotelRepository = hotelRepository;
        this.hotelMapper = hotelMapper;
    }

    @Transactional(readOnly = true)
    public List<HotelShortDto> getAllHotels() {
        return hotelRepository.findAll()
                .stream()
                .map(hotelMapper::toShortDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public HotelDetailedDto getHotelById(Long id) {
        return hotelRepository.findById(id)
                .map(hotelMapper::toDetailedDto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Отель с ID " + id + " не найден"));
    }

    @Transactional(readOnly = true)
    public List<HotelShortDto> searchHotels(String name, String brand, String city, String country, List<String> amenities) {
        var spec = HotelSpecifications.buildSearchSpecification(name, brand, city, country, amenities);

        return hotelRepository.findAll(spec)
                .stream()
                .map(hotelMapper::toShortDto)
                .toList();
    }

    @Transactional
    public HotelShortDto createHotel(HotelCreateDto createDto) {
        Hotel hotel = hotelMapper.toEntity(createDto);

        Hotel savedHotel = hotelRepository.save(hotel);

        return hotelMapper.toShortDto(savedHotel);
    }

    @Transactional
    public void addAmenities(Long id, List<String> amenitiesToAdd) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Отель с ID " + id + " не найден"));

        if (amenitiesToAdd != null && !amenitiesToAdd.isEmpty()) {
            List<String> currentAmenities = hotel.getAmenities();

            for (String amenity : amenitiesToAdd) {
                if (!currentAmenities.contains(amenity)) {
                    currentAmenities.add(amenity);
                }
            }
            hotelRepository.save(hotel);
        }
    }

    @Transactional(readOnly = true)
    public Map<String, Long> getHistogram(String param) {
        List<Object[]> results = switch (param.toLowerCase()) {
            case "brand" -> hotelRepository.countHotelsByBrand();
            case "city" -> hotelRepository.countHotelsByCity();
            case "country" -> hotelRepository.countHotelsByCountry();
            case "amenities" -> hotelRepository.countHotelsByAmenities();
            default -> throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Недопустимый параметр. Доступные параметры: brand, city, country, amenities"
            );
        };
        return results.stream()
                .collect(Collectors.toMap(
                        row -> (String) row[0],
                        row -> (Long) row[1]
                ));
    }
}