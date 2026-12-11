package org.the4thlaw.mewvies.backend.model;

import java.text.Normalizer;
import java.time.LocalDate;
import java.util.Locale;
import java.util.regex.Pattern;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import org.apache.commons.lang3.StringUtils;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

/**
 * Defines an entry in the movie database.
 * <p>
 * Autodetected colors fall in two categories:
 * </p>
 * <ul>
 * <li>The <strong>dominant</strong> color is the color which is most prominently featured in the image</li>
 * <li>The <strong>significant</strong> color is a color which is featured in the main palette, but which isn't a shade
 * of grey, if possible.</li>
 * </ul>
 */
// Warning: When changing this class, always clean and recompile from scratch.
// Lombok seems to mess with the Jackson serialization and the POST JSON bodies cannot be deserialized.
@Data
@Entity
@Table(name = "MOVIES")
public class Movie {
	private static final Pattern MARKERS_PATTERN = Pattern.compile("\\p{M}");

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

	@Column(name = "sort_title")
	private String sortTitle;

	@Column(name = "grouping_name")
	private String groupingName;

	@Column(name = "grouping_number")
	private Integer groupingNumber;

	@Column(name = "item_type")
	@NotNull
	@Enumerated(EnumType.STRING)
	private ItemType type;

	@Column
	@Positive
	private Integer duration;

	@Column(name = "release_year")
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
	private String comment;

	@Column(name = "loaned_to")
	private String loanedTo;

	@Column(name = "loan_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private LocalDate loanDate;

	@Column(name = "cover_url")
	private String coverUrl;

	@Column(name = "cover_dominant_color")
	private String coverDominantColor;

	@Column(name = "cover_significant_color")
	private String coverSignificantColor;

	@Column(name = "backdrop_url")
	private String backdropUrl;

	@Column(name = "backdrop_dominant_color")
	private String backdropDominantColor;

	@Column(name = "backdrop_significant_color")
	private String backdropSignificantColor;

	@Column(name = "tmdb_id")
	private Long tmdbID;

	@Version
	@Column(name = "change_version")
	private int version;

	private static String normalize(String input) {
		if (input == null) {
			return null;
		}
		return MARKERS_PATTERN
				.matcher(Normalizer.normalize(input, Normalizer.Form.NFKD))
				.replaceAll("");
	}

	public String getOrderString() {
		StringBuilder sb = new StringBuilder();

		if (StringUtils.isNotBlank(groupingName)) {
			sb.append(normalize(groupingName))
					.append("_")
					// Base the number on 1000 to allow negative numbers in case we forget something
					.append(String.format("%05d", 1000 + groupingNumber))
					.append("_");
		}

		if (StringUtils.isNotBlank(sortTitle)) {
			sb.append(normalize(sortTitle));
		} else {
			sb.append(normalize(localTitle));
		}

		sb.append("_")
				.append(id);

		return sb.toString().toLowerCase(Locale.FRENCH);
	}
}
