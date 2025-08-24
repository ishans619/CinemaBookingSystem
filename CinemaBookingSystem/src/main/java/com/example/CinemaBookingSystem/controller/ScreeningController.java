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

import com.example.CinemaBookingSystem.dto.ScreeningRequestDTO;
import com.example.CinemaBookingSystem.dto.ScreeningResponseDTO;
import com.example.CinemaBookingSystem.service.ScreeningService;

@RestController
@RequestMapping("/api/screening")
public class ScreeningController {
	
	@Autowired
	private ScreeningService service;
	
	@PostMapping
	public ResponseEntity<ScreeningResponseDTO> create(@RequestBody ScreeningRequestDTO dto){
		ScreeningResponseDTO newDto = service.createScreening(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(newDto);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ScreeningResponseDTO> getById(@PathVariable Long id){
		ScreeningResponseDTO dto = service.getById(id);
		return ResponseEntity.ok(dto);
	}
	
	@GetMapping
	public ResponseEntity<List<ScreeningResponseDTO>> getAll(){
		List<ScreeningResponseDTO> allScreenings = service.getAll();
		return ResponseEntity.ok(allScreenings);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ScreeningResponseDTO> update(@PathVariable Long id, @RequestBody ScreeningRequestDTO dto){
		ScreeningResponseDTO newDto = service.updateScreening(id, dto);
		return ResponseEntity.ok(newDto);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		service.deleteScreening(id);
		return ResponseEntity.noContent().build();
	}
}
