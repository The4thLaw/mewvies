package org.the4thlaw.mewvies.backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class NoSuchWatcherException extends RuntimeException {
	public NoSuchWatcherException(long id) {
		super("No watcher with ID " + id);
	}
}
