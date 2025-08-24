package com.example.CinemaBookingSystem.mapper;

import org.springframework.stereotype.Component;

import com.example.CinemaBookingSystem.dto.ScreeningRequestDTO;
import com.example.CinemaBookingSystem.dto.ScreeningResponseDTO;
import com.example.CinemaBookingSystem.entity.Movie;
import com.example.CinemaBookingSystem.entity.Screening;

@Component
public class ScreeningMapper {
	
	public static Screening toEntity(ScreeningRequestDTO dto, Movie movie) {
		Screening screening = new Screening();
		screening.setScheduleDateTime(dto.scheduleDateTime());
		screening.setAuditoriam(dto.auditoriam());
		screening.setMovie(movie);
		return screening;
	}
	
	public static ScreeningResponseDTO toDTO(Screening screening) {
		Movie movie = screening.getMovie();
		return new ScreeningResponseDTO(
				screening.getId(),
				screening.getScheduleDateTime(),
				screening.getAuditoriam(),
				movie.getId(),
				movie.getTitle()
		);
	}

}
