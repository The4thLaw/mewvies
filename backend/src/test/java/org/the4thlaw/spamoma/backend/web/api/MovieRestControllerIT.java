package org.the4thlaw.spamoma.backend.web.api;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import org.the4thlaw.spamoma.backend.SpamomaBackendApplication;

@SpringBootTest(classes = SpamomaBackendApplication.class)
@AutoConfigureMockMvc
@Transactional
@ExtendWith(SpringExtension.class)
class MovieRestControllerIT {
	@Autowired
	private MockMvc mvc;

	@Test
	void listMovies() throws Exception {
		// TODO: check ordering
		mvc.perform(get("/api/movies/")//
				.contentType(MediaType.APPLICATION_JSON))

				.andExpect(status().isOk())//
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$[0].id", is(1)))//
				.andExpect(jsonPath("$[0].originalTitle", is("Despicable Me")));
	}

	@Test
	void getMovie() throws Exception {
		mvc.perform(get("/api/movies/1")//
				.contentType(MediaType.APPLICATION_JSON))

				.andExpect(status().isOk())//
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.id", is(1)))//
				.andExpect(jsonPath("$.originalTitle", is("Despicable Me")));
	}

	@Test
	void notFoundHandlers() throws Exception {
		mvc.perform(get("/api/movies/42")//
				.contentType(MediaType.APPLICATION_JSON))//
				.andExpect(status().isNotFound());

		mvc.perform(delete("/api/movies/42"))//
				.andExpect(status().isNotFound());

		mvc.perform(put("/api/movies/42").contentType(MediaType.APPLICATION_JSON).content(//
				"{ \"id\": 42, \"originalTitle\": \"Abc\", \"localTitle\": \"Abc\" }"))//
				.andExpect(status().isNotFound());
	}

	@Test
	void saveNewMovie() throws Exception {
		mvc.perform(post("/api/movies/").contentType(MediaType.APPLICATION_JSON).content(//
				"{ \"tmdbid\": 38050,\n" + //
						"\"localTitle\": \"L'Agence\",\n" + //
						"\"originalTitle\": \"The Adjustment Bureau\",\n" + //
						"\"type\": \"MOVIE\",\n" + //
						"\"duration\": 105,\n" + //
						"\"year\": 2011,\n" + //
						"\"medium\": \"Blu-Ray\",\n" + //
						"\"originalVersion\": true,\n" + //
						"\"translated\": true,\n" + //
						"\"subtitled\": true,\n" + //
						"\"viewed\": false,\n" + //
						"\"loanedTo\": \"X\",\n" + //
						"\"loanDate\": \"2018-12-31\",\n" + //
						"\"thumbnail\": \"URL1\",\n" + //
						"\"cover\": \"URL2\" }"))

				.andExpect(status().isOk())//
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))//
				.andExpect(jsonPath("$.localTitle", is("L'Agence")))//
				.andExpect(jsonPath("$.id", notNullValue()));

	}

	@Test
	void updateMovie() throws Exception {
		mvc.perform(put("/api/movies/2").contentType(MediaType.APPLICATION_JSON).content(//
				"{ \"id\": 2, \"originalTitle\": \"Pacific Rim 2\", \"localTitle\": \"Pacific Rim 2\", \"type\": \"MOVIE\" }"))

				.andExpect(status().isOk())//
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.id", is(2)))//
				.andExpect(jsonPath("$.originalTitle", is("Pacific Rim 2")));
	}

	@Test
	void deleteMovie() throws Exception {
		mvc.perform(delete("/api/movies/2"))//
				.andExpect(status().isOk());

		mvc.perform(get("/api/movies/2")//
				.contentType(MediaType.APPLICATION_JSON))//
				.andExpect(status().isNotFound());
	}
}
