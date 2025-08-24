package com.example.CinemaBookingSystem.dto;

import java.util.List;

public record MovieResponseDTO(Long id, String title, String genre, List<ScreeningResponseDTO> screenings) {

}
