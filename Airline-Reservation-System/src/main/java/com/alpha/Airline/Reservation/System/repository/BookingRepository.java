package com.alpha.Airline.Reservation.System.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.Airline.Reservation.System.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer>{

//	public Optional<Booking> findByPassengerPhoneno(long phoneno);

	public Optional<Booking> findByPassengerPhoneno(long phoneno);

}
