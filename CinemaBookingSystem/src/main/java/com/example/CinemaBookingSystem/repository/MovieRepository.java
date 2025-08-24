package com.example.CinemaBookingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CinemaBookingSystem.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
	

}
