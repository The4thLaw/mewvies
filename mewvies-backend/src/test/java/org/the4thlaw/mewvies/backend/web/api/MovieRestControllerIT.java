package org.the4thlaw.mewvies.backend.web.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import org.the4thlaw.mewvies.backend.MewviesBackendApplication;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = MewviesBackendApplication.class)
@AutoConfigureMockMvc
@Transactional(readOnly = true)
class MovieRestControllerIT {
	@Autowired
	private MockMvc mvc;

	@Test
	void listMovies() throws Exception {
		mvc.perform(get("/api/movies/")//
				.contentType(MediaType.APPLICATION_JSON))

				.andExpect(status().isOk())//
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$[0].id", is(1)))
				.andExpect(jsonPath("$[0].originalTitle", is("Casino Royale")))
				.andExpect(jsonPath("$[1].id", is(3)))
				.andExpect(jsonPath("$[1].originalTitle", is("Quantum of Solace")));
	}

	@Test
	void getMovie() throws Exception {
		mvc.perform(get("/api/movies/1")//
				.contentType(MediaType.APPLICATION_JSON))

				.andExpect(status().isOk())//
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.id", is(1)))//
				.andExpect(jsonPath("$.originalTitle", is("Casino Royale")));
	}

	@Test
	void notFoundHandlers() throws Exception {
		mvc.perform(get("/api/movies/42")//
				.contentType(MediaType.APPLICATION_JSON))//
				.andExpect(r -> r.getResponse().getContentAsString().equals("sdfsfsdfsdf"))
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
				"""
						{
							"tmdbid": 38050,
							"localTitle": "L'Agence",
							"originalTitle": "The Adjustment Bureau",
							"type": "MOVIE",
							"duration": 105,
							"year": 2011,
							"medium": "Blu-Ray",
							"originalVersion": true,
							"translated": true,
							"subtitled": true,
							"viewed": false,
							"loanedTo": "X",
							"loanDate": "2018-12-31",
							"thumbnail": "URL1",
							"cover": "URL2"
						}"""))

				.andExpect(status().isOk())//
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))//
				.andExpect(jsonPath("$.localTitle", is("L'Agence")))//
				.andExpect(jsonPath("$.id", notNullValue()));

	}

	@Test
	void updateMovie() throws Exception {
		mvc.perform(put("/api/movies/1").contentType(MediaType.APPLICATION_JSON).content(//
				"""
						{
							"id": 1,
							"originalTitle": "Pacific Rim 2",
							"localTitle": "Pacific Rim 2",
							"type": "MOVIE",
							"version": 1
						}"""))

				.andExpect(status().isOk())//
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.id", is(1)))
				.andExpect(jsonPath("$.originalTitle", is("Pacific Rim 2")));
	}

	@Test
	void deleteMovie() throws Exception {
		mvc.perform(delete("/api/movies/3"))//
				.andExpect(status().isOk());

		mvc.perform(get("/api/movies/3")//
				.contentType(MediaType.APPLICATION_JSON))//
				.andExpect(status().isNotFound());
	}
}
