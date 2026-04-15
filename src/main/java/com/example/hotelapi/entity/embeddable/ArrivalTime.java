package com.example.hotelapi.entity.embeddable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class ArrivalTime {
    @Column(name = "check_in_time")
    private String checkIn;
    @Column(name = "check_out_time")
    private String checkOut;
}