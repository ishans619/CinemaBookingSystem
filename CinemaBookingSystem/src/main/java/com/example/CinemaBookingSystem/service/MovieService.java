package com.example.CinemaBookingSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.CinemaBookingSystem.dto.MovieRequestDTO;
import com.example.CinemaBookingSystem.dto.MovieResponseDTO;
import com.example.CinemaBookingSystem.entity.Movie;
import com.example.CinemaBookingSystem.mapper.MovieMapper;
import com.example.CinemaBookingSystem.repository.MovieRepository;

@Service
public class MovieService {
	
	@Autowired
	private MovieRepository movieRepository;
	
	public MovieResponseDTO createMovie(MovieRequestDTO dto) {
		Movie movie = MovieMapper.toEntity(dto);
		return MovieMapper.toDTO(movieRepository.save(movie));
	}
	
	public MovieResponseDTO getMovieById(Long id) {
		Movie movie = movieRepository.findById(id).orElseThrow(() -> new RuntimeException("this movie not found"));
		return MovieMapper.toDTO(movie);
	}
	
	public List<MovieResponseDTO> getAllMovies(){
		List<MovieResponseDTO> allMovies = movieRepository.findAll(Sort.by(Sort.Direction.ASC, "id")).stream().map(MovieMapper::toDTO).toList();
		return allMovies;
	}
	
	public MovieResponseDTO updateMovie(Long id, MovieRequestDTO dto) {
		Movie movie = movieRepository.findById(id).orElseThrow(() -> new RuntimeException("this movie not found"));
		movie.setTitle(dto.title());
		movie.setGenre(dto.genre());
		return MovieMapper.toDTO(movie);
	}
	
	public void deleteMovie(Long id) {
		movieRepository.deleteById(id);
	}
}
