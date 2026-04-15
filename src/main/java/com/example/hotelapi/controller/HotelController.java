package com.example.hotelapi.controller;

import com.example.hotelapi.dto.HotelCreateDto;
import com.example.hotelapi.dto.HotelDetailedDto;
import com.example.hotelapi.dto.HotelShortDto;
import com.example.hotelapi.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view")
@Tag(name = "Hotels", description = "API для работы с отелями")
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping("/hotels")
    @Operation(summary = "Получение списка всех отелей с их краткой информацией")
    public List<HotelShortDto> getAllHotels() {
        return hotelService.getAllHotels();
    }

    @GetMapping("/hotels/{id}")
    @Operation(summary = "Получение расширенной информации по конкретному отелю")
    public HotelDetailedDto getHotelById(@PathVariable Long id) {
        return hotelService.getHotelById(id);
    }

    @GetMapping("/search")
    @Operation(summary = "Поиск отелей по параметрам (name, brand, city, country, amenities)")
    public List<HotelShortDto> searchHotels(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) List<String> amenities) {

        return hotelService.searchHotels(name, brand, city, country, amenities);
    }

    @PostMapping("/hotels")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Создание нового отеля")
    public HotelShortDto createHotel(@RequestBody HotelCreateDto createDto) {
        return hotelService.createHotel(createDto);
    }

    @PostMapping("/hotels/{id}/amenities")
    @Operation(summary = "Добавление списка удобств (amenities) к отелю")
    public void addAmenitiesToHotel(
            @PathVariable Long id,
            @RequestBody List<String> amenities) {
        hotelService.addAmenities(id, amenities);
    }

    @GetMapping("/histogram/{param}")
    @Operation(summary = "Получение гистограммы отелей по указанному параметру (brand, city, country, amenities)")
    public Map<String, Long> getHistogram(@PathVariable String param) {
        return hotelService.getHistogram(param);
    }
}