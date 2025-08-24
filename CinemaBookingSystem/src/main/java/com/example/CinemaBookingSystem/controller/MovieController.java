package com.example.CinemaBookingSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CinemaBookingSystem.dto.MovieRequestDTO;
import com.example.CinemaBookingSystem.dto.MovieResponseDTO;
import com.example.CinemaBookingSystem.service.MovieService;

@RestController
@RequestMapping("/api/movie")
public class MovieController {
	
	@Autowired
	private MovieService service;
	
	@PostMapping
	public ResponseEntity<MovieResponseDTO> create(@RequestBody MovieRequestDTO dto){
		MovieResponseDTO newDto = service.createMovie(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(newDto);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<MovieResponseDTO> getById(@PathVariable Long id){
		MovieResponseDTO dto = service.getMovieById(id);
		return ResponseEntity.ok(dto);
	}
	
	@GetMapping
	public ResponseEntity<List<MovieResponseDTO>> getAll(){
		List<MovieResponseDTO> allMovies = service.getAllMovies();
		return ResponseEntity.ok(allMovies);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<MovieResponseDTO> update(@PathVariable Long id, @RequestBody MovieRequestDTO dto){
		MovieResponseDTO newDto = service.updateMovie(id, dto);
		return ResponseEntity.ok(newDto);
 	}
	
	@DeleteMapping("/id")
	public ResponseEntity<Void> deleteById(@PathVariable Long id){
		service.deleteMovie(id);
		return ResponseEntity.noContent().build();
	}
}
