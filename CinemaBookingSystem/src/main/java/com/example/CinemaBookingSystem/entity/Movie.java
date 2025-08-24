package com.example.CinemaBookingSystem.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name  = "movie")
public class Movie {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "title", nullable = false)
	private String title;
	
	@Column(name  = "genre", nullable = false)
	private String genre;
	
	@OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Screening> screenings = new ArrayList<>();
	
	public void addScreening(Screening screening) {
		screenings.add(screening);
		screening.setMovie(this);
	}
	
	public void removeScreening(Screening screening) {
		screenings.remove(screening);
		screening.setMovie(null);
	}

	public Movie() {
		super();
	}

	public Movie(Long id, String title, String genre, List<Screening> screenings) {
		super();
		this.id = id;
		this.title = title;
		this.genre = genre;
		this.screenings = screenings;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public List<Screening> getScreenings() {
		return screenings;
	}

	public void setScreenings(List<Screening> screenings) {
		this.screenings = screenings;
	}

}
