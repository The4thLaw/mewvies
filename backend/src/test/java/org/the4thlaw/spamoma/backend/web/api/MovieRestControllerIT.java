package org.the4thlaw.spamoma.backend.web.api;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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

	// TODO: find a way to init the database

	@Test
	public void listMovies() throws Exception {
		mvc.perform(get("/api/movies/")//
				.contentType(MediaType.APPLICATION_JSON))

				.andExpect(status().isOk())//
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$[0].id", is(1)))//
				.andExpect(jsonPath("$[0].originalTitle", is("Despicable Me")));
	}
}
