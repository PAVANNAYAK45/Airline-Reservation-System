package com.alpha.Airline.Reservation.System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.Airline.Reservation.System.entity.Flight;

public interface FlightRepository extends JpaRepository<Flight, Integer>{
	
}
