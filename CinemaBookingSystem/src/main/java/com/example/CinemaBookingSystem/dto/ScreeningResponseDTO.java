package com.example.CinemaBookingSystem.dto;

import java.time.LocalDateTime;

public record ScreeningResponseDTO(Long id, LocalDateTime scheduleDateTime, String auditoriam, Long movieId, String movieTitle) {

}
