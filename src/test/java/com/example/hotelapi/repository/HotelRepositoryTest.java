package com.example.hotelapi.repository;

import com.example.hotelapi.entity.Hotel;
import com.example.hotelapi.entity.embeddable.Address;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class HotelRepositoryTest {

    @Autowired
    private HotelRepository hotelRepository;

    @Test
    void countHotelsByCity_ShouldReturnCorrectGrouping() {
        Hotel h1 = new Hotel();
        h1.setName("Hotel 1");
        Address a1 = new Address();
        a1.setCity("Minsk");
        h1.setAddress(a1);

        Hotel h2 = new Hotel();
        h2.setName("Hotel 2");
        Address a2 = new Address();
        a2.setCity("Minsk");
        h2.setAddress(a2);

        Hotel h3 = new Hotel();
        h3.setName("Hotel 3");
        Address a3 = new Address();
        a3.setCity("Brest");
        h3.setAddress(a3);

        hotelRepository.saveAll(List.of(h1, h2, h3));

        List<Object[]> results = hotelRepository.countHotelsByCity();
        Map<String, Long> histogram = results.stream()
                .collect(Collectors.toMap(r -> (String) r[0], r -> (Long) r[1]));

        assertEquals(3L, histogram.get("Minsk"));
        assertEquals(1L, histogram.get("Brest"));
    }
}