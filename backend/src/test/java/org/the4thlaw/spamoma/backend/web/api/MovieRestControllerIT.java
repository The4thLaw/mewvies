package org.the4thlaw.spamoma.backend.web.api;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.the4thlaw.spamoma.backend.SpamomaBackendApplication;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = SpamomaBackendApplication.class)
@AutoConfigureMockMvc
public class MovieRestControllerIT {
	@Autowired
	private MockMvc mvc;

	@Test
	public void listMovies() throws Exception {
		mvc.perform(get("/api/movies/")//
				.contentType(MediaType.APPLICATION_JSON))

				.andExpect(status().isOk())//
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$[0].id", is(1)))//
				.andExpect(jsonPath("$[0].originalTitle", is("Despicable Me")));
	}

	@Test
	public void saveNewMovie() throws Exception {
		mvc.perform(post("/api/movies/").contentType(MediaType.APPLICATION_JSON).content(//
				"{ \"tmdbid\": 38050,\n" + //
						"\"localTitle\": \"L'Agence\",\n" + //
						"\"originalTitle\": \"The Adjustment Bureau\",\n" + //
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
}
