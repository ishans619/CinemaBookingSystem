package com.example.CinemaBookingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CinemaBookingSystem.entity.Screening;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {

}
