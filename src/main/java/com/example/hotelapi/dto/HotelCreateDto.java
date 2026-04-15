package com.example.hotelapi.dto;

public record HotelCreateDto(
        String name,
        String description,
        String brand,
        AddressDto address,
        ContactsDto contacts,
        ArrivalTimeDto arrivalTime
) {
    public record AddressDto(
            String houseNumber,
            String street,
            String city,
            String country,
            String postCode
    ) {
    }

    public record ContactsDto(
            String phone,
            String email
    ) {
    }

    public record ArrivalTimeDto(
            String checkIn,
            String checkOut
    ) {
    }
}
