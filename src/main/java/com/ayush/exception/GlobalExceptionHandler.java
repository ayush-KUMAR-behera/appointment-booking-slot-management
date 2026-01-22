package com.ayush.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handelGenericException(Exception ex) throws Exception{
		   if (ex.getClass().getName().contains("springdoc")) {
		        throw ex;
		    }
		ErrorResponse response=new ErrorResponse();
		response.setTimestamp(LocalDateTime.now());
		response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
		response.setErrors(null);
		return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex) {

	    Map<String, String> errors = new HashMap<>();

	    List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();

	    for (FieldError error : fieldErrors) {
	        errors.put(error.getField(), error.getDefaultMessage());
	    }

	   ErrorResponse response=new ErrorResponse();
	   response.setErrors(errors);
	   response.setMessage("Validation error");
	   response.setTimestamp(LocalDateTime.now());
	   response.setStatus(HttpStatus.BAD_REQUEST.value());

	    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handelResourceNotFound(ResourceNotFoundException ex){
		
			ErrorResponse response=new ErrorResponse();
			response.setErrors(null);
			response.setMessage(ex.getMessage());
			response.setTimestamp(LocalDateTime.now());
			response.setStatus(HttpStatus.BAD_REQUEST.value());
			return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(SlotAlreadyBookedException.class)
	public ResponseEntity<ErrorResponse> handelSlotAlreadyBooked(SlotAlreadyBookedException ex){
		
			ErrorResponse response=new ErrorResponse();
			response.setErrors(null);
			response.setMessage(ex.getMessage());
			response.setTimestamp(LocalDateTime.now());
			response.setStatus(HttpStatus.BAD_REQUEST.value());
			return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(InvalidTimeSlotException.class)
	public ResponseEntity<ErrorResponse> handeInvalidTimeSlot(InvalidTimeSlotException ex){
		
			ErrorResponse response=new ErrorResponse();
			response.setErrors(null);
			response.setMessage(ex.getMessage());
			response.setTimestamp(LocalDateTime.now());
			response.setStatus(HttpStatus.BAD_REQUEST.value());
			return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
	}

	
	

}
