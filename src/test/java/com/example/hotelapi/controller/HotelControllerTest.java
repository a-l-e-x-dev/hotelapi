package com.example.hotelapi.controller;

import com.example.hotelapi.dto.HotelShortDto;
import com.example.hotelapi.service.HotelService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HotelController.class)
class HotelControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private HotelService hotelService;

    @Test
    void getAllHotels_ShouldReturn200AndJsonArray() throws Exception {
        when(hotelService.getAllHotels()).thenReturn(List.of(
                new HotelShortDto(1L, "Hotel 1", null, "Address", null)
        ));

        mockMvc.perform(get("/property-view/hotels"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Hotel 1"));
    }

    @Test
    void createHotel_ShouldReturn201Created() throws Exception {
        String jsonRequest = """
                {
                    "name": "New Hotel",
                    "brand": "Hilton"
                }
                """;

        when(hotelService.createHotel(any())).thenReturn(
                new HotelShortDto(2L, "New Hotel", null, null, null)
        );

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.name").value("New Hotel"));
    }
}