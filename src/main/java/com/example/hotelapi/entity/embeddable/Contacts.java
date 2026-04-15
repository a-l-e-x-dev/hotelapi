package com.example.hotelapi.entity.embeddable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class Contacts {
    private String phone;
    @Column(name = "contact_email")
    private String email;
}