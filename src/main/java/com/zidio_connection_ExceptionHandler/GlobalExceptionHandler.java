package com.zidio_connection_ExceptionHandler;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.bind.MethodArgumentNotValidException;


@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse>handleResourceNotFound(ResourceNotFoundException ex,WebRequest request){
		ErrorResponse error =new ErrorResponse(
				LocalDateTime.now(),HttpStatus.NOT_FOUND.value(),"Resource Not Found",ex.getMessage(),request.getDescription(false));
				
				return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
				
	}
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex, WebRequest request) {
	    String message = ex.getBindingResult().getFieldError() != null
	            ? ex.getBindingResult().getFieldError().getDefaultMessage()
	            : "Validation error";

	    ErrorResponse error = new ErrorResponse(
	            LocalDateTime.now(),
	            HttpStatus.BAD_REQUEST.value(),
	            "Validation Error",
	            message,
	            request.getDescription(false)
	    );

	    return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse>handleGlobalException(Exception ex,WebRequest request){
		ErrorResponse error =new ErrorResponse(
				LocalDateTime.now(),HttpStatus.INTERNAL_SERVER_ERROR.value(),"Internal Server Error",ex.getMessage(),request.getDescription(false));
		return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);		
	}
}
