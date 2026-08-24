package com.alpha.Airline.Reservation.System.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Booking {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	@ManyToOne
	private Flight flight;
	@ManyToOne
	private Passengers passenger;
	@Enumerated(EnumType.STRING)
	private BookingStatus status;
	private LocalDateTime bookingDate;
	public Booking(Flight flight, Passengers passenger, BookingStatus status, LocalDateTime bookingDate) {
		this.flight = flight;
		this.passenger = passenger;
		this.status = status;
		this.bookingDate = bookingDate;
	}
	public Booking() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Flight getFlight() {
		return flight;
	}
	public void setFlight(Flight flight) {
		this.flight = flight;
	}
	public Passengers getPassenger() {
		return passenger;
	}
	public void setPassenger(Passengers passenger) {
		this.passenger = passenger;
	}
	public BookingStatus getStatus() {
		return status;
	}
	public void setStatus(BookingStatus status) {
		this.status = status;
	}
	public LocalDateTime getBookingDate() {
		return bookingDate;
	}
	public void setBooking(LocalDateTime bookingDate) {
		this.bookingDate = bookingDate;
	}
	
	
}
