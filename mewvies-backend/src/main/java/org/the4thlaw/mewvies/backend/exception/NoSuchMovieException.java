package org.the4thlaw.mewvies.backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class NoSuchMovieException extends RuntimeException {
	public NoSuchMovieException(long id) {
		super("No movie with ID " + id);
	}
}
