package com.example.CinemaBookingSystem.dto;

import java.time.LocalDateTime;

public record ScreeningRequestDTO(LocalDateTime scheduleDateTime, String auditoriam, Long movieId) {

}
