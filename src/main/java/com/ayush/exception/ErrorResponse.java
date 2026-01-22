package com.ayush.exception;

import java.time.LocalDateTime;
import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorResponse {

	private LocalDateTime timestamp;
	private int status;
	private String message;
	private Map<String,String> errors;
	
}
