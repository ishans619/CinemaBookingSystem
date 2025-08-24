package com.example.CinemaBookingSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.CinemaBookingSystem.dto.ScreeningRequestDTO;
import com.example.CinemaBookingSystem.dto.ScreeningResponseDTO;
import com.example.CinemaBookingSystem.entity.Movie;
import com.example.CinemaBookingSystem.entity.Screening;
import com.example.CinemaBookingSystem.mapper.ScreeningMapper;
import com.example.CinemaBookingSystem.repository.MovieRepository;
import com.example.CinemaBookingSystem.repository.ScreeningRepository;

@Service
public class ScreeningService {
	
	@Autowired
	private ScreeningRepository screeningRepository;
	
	@Autowired
	private MovieRepository movieRepository;
	
	public ScreeningResponseDTO createScreening(ScreeningRequestDTO dto) {
		Movie movie = movieRepository.findById(dto.movieId()).orElseThrow(() -> new RuntimeException("movie not found"));
		Screening screening = ScreeningMapper.toEntity(dto, movie);
		return ScreeningMapper.toDTO(screeningRepository.save(screening));
	}
	
	public ScreeningResponseDTO getById(Long id) {
		Screening screening = screeningRepository.findById(id).orElseThrow(() -> new RuntimeException("screening not found"));
		return ScreeningMapper.toDTO(screening);
	}
	
	public List<ScreeningResponseDTO> getAll(){
		List<ScreeningResponseDTO> allScreenings = screeningRepository.findAll(Sort.by(Sort.Direction.ASC, "id")).stream().map(ScreeningMapper::toDTO).toList();
		return allScreenings;
	}
	
	public ScreeningResponseDTO updateScreening(Long id, ScreeningRequestDTO dto) {
		Screening screening = screeningRepository.findById(id).orElseThrow(() -> new RuntimeException("screening not found"));
		screening.setScheduleDateTime(dto.scheduleDateTime());
		screening.setAuditoriam(dto.auditoriam());
		if(!screening.getMovie().getId().equals(dto.movieId())) {
			Movie movie = movieRepository.findById(dto.movieId()).orElseThrow(() -> new RuntimeException("movie not found"));
			screening.setMovie(movie);
		}
		
		return ScreeningMapper.toDTO(screeningRepository.save(screening));
	}
	
	public void deleteScreening(Long id) {
		screeningRepository.deleteById(id);
	}
}
