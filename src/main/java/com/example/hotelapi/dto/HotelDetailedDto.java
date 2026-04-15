package com.example.hotelapi.dto;

import java.util.List;

public record HotelDetailedDto(
        Long id,
        String name,
        String description,
        String brand,
        AddressDto address,
        ContactsDto contacts,
        ArrivalTimeDto arrivalTime,
        List<String> amenities
) {
    public record AddressDto(String houseNumber, String street, String city, String country, String postCode) {}
    public record ContactsDto(String phone, String email) {}
    public record ArrivalTimeDto(String checkIn, String checkOut) {}
}