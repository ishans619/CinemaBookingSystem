package com.example.CinemaBookingSystem.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.CinemaBookingSystem.dto.MovieRequestDTO;
import com.example.CinemaBookingSystem.dto.MovieResponseDTO;
import com.example.CinemaBookingSystem.dto.ScreeningResponseDTO;
import com.example.CinemaBookingSystem.entity.Movie;

@Component
public class MovieMapper {
	
	public static Movie toEntity(MovieRequestDTO dto) {
		Movie movie = new Movie();
		movie.setTitle(dto.title());
		movie.setGenre(dto.genre());
		return movie;
	}
	
	public static MovieResponseDTO toDTO(Movie movie) {
		List<ScreeningResponseDTO> list = movie.getScreenings().stream().map(ScreeningMapper::toDTO).toList();
		return new MovieResponseDTO(
				movie.getId(),
				movie.getTitle(),
				movie.getGenre(),
				list
		);
	}

}
