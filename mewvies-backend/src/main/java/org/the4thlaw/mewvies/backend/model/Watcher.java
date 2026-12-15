package org.the4thlaw.mewvies.backend.model;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

@Data
@Entity
@Table(name = "WATCHERS")
public class Watcher {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long id;

	@Column
	@NotBlank
	private String name;

	@Column
	@NotBlank
	private String avatar;

	@Column(name = "COLOR_MODE")
	@NotBlank
	private String colorMode;

	@JsonIgnore
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "watchers_favourite_movies", joinColumns = @JoinColumn(name = "watcher_id"), //
			inverseJoinColumns = @JoinColumn(name = "movie_id"))
	private Set<Movie> favouriteMovies;

	@JsonIgnore
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "watchers_watch_list", joinColumns = @JoinColumn(name = "watcher_id"), //
			inverseJoinColumns = @JoinColumn(name = "movie_id"))
	private Set<Movie> watchList;
}
