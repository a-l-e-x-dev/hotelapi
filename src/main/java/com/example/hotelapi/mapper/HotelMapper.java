package com.example.hotelapi.mapper;

import com.example.hotelapi.dto.HotelCreateDto;
import com.example.hotelapi.dto.HotelDetailedDto;
import com.example.hotelapi.dto.HotelShortDto;
import com.example.hotelapi.entity.Hotel;
import com.example.hotelapi.entity.embeddable.Address;
import com.example.hotelapi.entity.embeddable.ArrivalTime;
import com.example.hotelapi.entity.embeddable.Contacts;
import org.springframework.stereotype.Component;

@Component
public class HotelMapper {

    public HotelShortDto toShortDto(Hotel hotel) {
        if (hotel == null) return null;

        String formattedAddress = null;
        if (hotel.getAddress() != null) {
            Address a = hotel.getAddress();
            formattedAddress = String.format("%s %s, %s, %s, %s",
                    a.getHouseNumber(), a.getStreet(), a.getCity(), a.getPostCode(), a.getCountry());
        }

        String phone = hotel.getContacts() != null ? hotel.getContacts().getPhone() : null;

        return new HotelShortDto(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                formattedAddress,
                phone
        );
    }

    public HotelDetailedDto toDetailedDto(Hotel hotel) {
        if (hotel == null) return null;

        HotelDetailedDto.AddressDto addressDto = null;
        if (hotel.getAddress() != null) {
            addressDto = new HotelDetailedDto.AddressDto(
                    hotel.getAddress().getHouseNumber(),
                    hotel.getAddress().getStreet(),
                    hotel.getAddress().getCity(),
                    hotel.getAddress().getCountry(),
                    hotel.getAddress().getPostCode()
            );
        }

        HotelDetailedDto.ContactsDto contactsDto = null;
        if (hotel.getContacts() != null) {
            contactsDto = new HotelDetailedDto.ContactsDto(
                    hotel.getContacts().getPhone(),
                    hotel.getContacts().getEmail()
            );
        }

        HotelDetailedDto.ArrivalTimeDto arrivalDto = null;
        if (hotel.getArrivalTime() != null) {
            arrivalDto = new HotelDetailedDto.ArrivalTimeDto(
                    hotel.getArrivalTime().getCheckIn(),
                    hotel.getArrivalTime().getCheckOut()
            );
        }

        return new HotelDetailedDto(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                hotel.getBrand(),
                addressDto,
                contactsDto,
                arrivalDto,
                hotel.getAmenities()
        );
    }

    public Hotel toEntity(HotelCreateDto dto) {
        if (dto == null) {
            return null;
        }

        Hotel hotel = new Hotel();
        hotel.setName(dto.name());
        hotel.setDescription(dto.description());
        hotel.setBrand(dto.brand());

        if (dto.address() != null) {
            Address address = new Address();
            address.setHouseNumber(dto.address().houseNumber());
            address.setStreet(dto.address().street());
            address.setCity(dto.address().city());
            address.setCountry(dto.address().country());
            address.setPostCode(dto.address().postCode());
            hotel.setAddress(address);
        }

        if (dto.contacts() != null) {
            Contacts contacts = new Contacts();
            contacts.setPhone(dto.contacts().phone());
            contacts.setEmail(dto.contacts().email());
            hotel.setContacts(contacts);
        }

        if (dto.arrivalTime() != null) {
            ArrivalTime arrivalTime = new ArrivalTime();
            arrivalTime.setCheckIn(dto.arrivalTime().checkIn());
            arrivalTime.setCheckOut(dto.arrivalTime().checkOut());
            hotel.setArrivalTime(arrivalTime);
        }

        return hotel;
    }
}