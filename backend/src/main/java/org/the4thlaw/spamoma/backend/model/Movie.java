package org.the4thlaw.spamoma.backend.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;

import lombok.Data;

// Warning: When changing this class, always clean and recompile from scratch.
// Lombok seems to mess with the Jackson serialization and the POST JSON bodies cannot be deserialized.
@Data
@Entity
@Table(name = "MOVIES")
public class Movie {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long id;

	@Column(name = "local_title")
	@NotBlank
	private String localTitle;

	@Column(name = "original_title")
	@NotBlank
	private String originalTitle;

	@Column
	@Positive
	private Integer duration;

	@Column
	@Positive
	private Integer year;

	@Column
	private String medium;

	@Column(name = "original_version")
	private boolean originalVersion;

	@Column
	private boolean translated;

	@Column
	private boolean subtitled;

	@Column
	private boolean viewed;

	@Column(name = "loaned_to")
	private String loanedTo;

	@Column(name = "loan_date")
	private String loanDate;
	
	@Column(name = "cover_url")
	private String coverUrl;
	
	@Column(name = "cover_color")
	private String coverColor;

	@Column(name = "backdrop_url")
	private String backdropUrl;
	
	@Column(name = "backdrop_color")
	private String backdropColor;

	@Column(name = "tmdb_id")
	private Long tmdbID;
}
