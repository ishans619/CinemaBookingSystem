package com.example.CinemaBookingSystem.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "screening")
public class Screening {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "scheduleDateTime", nullable = false)
	private LocalDateTime scheduleDateTime;
	
	@Column(name = "auditoriam", nullable = false)
	private String auditoriam;
	
	@ManyToOne
	@JoinColumn(name = "movie_id")
	private Movie movie;

	public Screening() {
		super();
	}

	public Screening(Long id, LocalDateTime scheduleDateTime, String auditoriam, Movie movie) {
		super();
		this.id = id;
		this.scheduleDateTime = scheduleDateTime;
		this.auditoriam = auditoriam;
		this.movie = movie;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDateTime getScheduleDateTime() {
		return scheduleDateTime;
	}

	public void setScheduleDateTime(LocalDateTime scheduleDateTime) {
		this.scheduleDateTime = scheduleDateTime;
	}

	public String getAuditoriam() {
		return auditoriam;
	}

	public void setAuditoriam(String auditoriam) {
		this.auditoriam = auditoriam;
	}

	public Movie getMovie() {
		return movie;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	}
	
	

}
