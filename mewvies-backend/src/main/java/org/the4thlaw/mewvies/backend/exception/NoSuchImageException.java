package org.the4thlaw.mewvies.backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class NoSuchImageException extends RuntimeException {
	public NoSuchImageException(String name) {
		super("No image with name " + name);
	}
}
