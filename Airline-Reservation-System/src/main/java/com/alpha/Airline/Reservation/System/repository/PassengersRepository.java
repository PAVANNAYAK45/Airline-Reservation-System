package com.alpha.Airline.Reservation.System.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.Airline.Reservation.System.entity.Passengers;

public interface PassengersRepository extends JpaRepository<Passengers, Integer>{

	public Optional<Passengers> findByPhoneno(long phoneno);

}
