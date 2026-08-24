package com.alpha.Airline.Reservation.System.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.Airline.Reservation.System.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(PassengerNotFoundException.class)
	public ResponseStructure<String> handleStudentNotFoundException() {
		ResponseStructure<String> rs= new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("PASSENGERS NOT FOUND");
		rs.setData("PASSENGERS NOT FOUND");
		return rs;
	}
}
