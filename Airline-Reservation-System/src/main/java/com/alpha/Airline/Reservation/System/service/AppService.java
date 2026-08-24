package com.alpha.Airline.Reservation.System.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.Airline.Reservation.System.dto.ResponseStructure;
import com.alpha.Airline.Reservation.System.entity.Booking;
import com.alpha.Airline.Reservation.System.entity.Flight;
import com.alpha.Airline.Reservation.System.entity.Passengers;
import com.alpha.Airline.Reservation.System.exception.PassengerNotFoundException;
import com.alpha.Airline.Reservation.System.repository.BookingRepository;
import com.alpha.Airline.Reservation.System.repository.FlightRepository;
import com.alpha.Airline.Reservation.System.repository.PassengersRepository;


@Service
public class AppService {
	@Autowired
	FlightRepository flightrepo;
	@Autowired
	PassengersRepository passrepo;
	@Autowired
	BookingRepository bookrepo;

	public void saveFlights(Flight f) {
		flightrepo.save(f);
		System.out.println("FLIGHT ARE SAVED");
	}

	public void savePassenger(Passengers passenger) {
        passrepo.save(passenger);
    }

	public void saveBookings(Booking b) {
		bookrepo.save(b);
	}

	public ResponseStructure<Flight> findFlight(int id) {
		Optional<Flight> fliopt = flightrepo.findById(id);
		ResponseStructure<Flight> rs = new ResponseStructure<Flight>();
		if(fliopt.isPresent()) {
			Flight f= fliopt.get();
			rs.setStatuscode(HttpStatus.FOUND.value());
			rs.setMessage("FLIGHT WITH ID:"+id+"FOUND");
			rs.setData(f);
		} else {
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMessage("FLIGHT WITH ID:"+id+"NOT FOUND");
			rs.setData(null);
		}
		return rs;
		

}

	public ResponseStructure<Passengers> findByPhone(long phoneno) {
		Optional<Passengers> passopt = passrepo.findByPhoneno(phoneno);
		ResponseStructure<Passengers> rs = new ResponseStructure<Passengers>();
		if(passopt.isPresent()) {
			Passengers p= passopt.get();
			rs.setStatuscode(HttpStatus.FOUND.value());
			rs.setMessage("PASSENGERS WITH PHONE:" + phoneno + "FOUND");
			rs.setData(p);
		} else {
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMessage("PASSENGERS WITH PHONE:" + phoneno + "NOT FOUND");
			rs.setData(null);
		}
		return rs;
	}

	public ResponseStructure<Booking> findBookingsByPhoneno(long phoneno) {
		Optional<Booking> bookopt = bookrepo.findByPassengerPhoneno(phoneno);
		ResponseStructure<Booking> rs = new ResponseStructure<Booking>();
		if(bookopt.isPresent()) {
			Booking b = bookopt.get();
			rs.setStatuscode(HttpStatus.FOUND.value());
			rs.setMessage("BOOKINGS WITH PHONENO :"+ phoneno + "FOUND");
			rs.setData(b);
		} else {
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMessage("BOOKINGS WITH PHONENO :"+ phoneno + "NOT FOUND");
			rs.setData(null);
		}
		return rs;
	}

	public ResponseStructure<List<Flight>> getAllFlights() {
		List<Flight> fli = flightrepo.findAll();
		ResponseStructure<List<Flight>> rs = new ResponseStructure<List<Flight>>();
		if(fli.isEmpty()) {
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMessage("NOT FOUND ALL FLIGHTS");
			rs.setData(null);	
		} else {
			rs.setStatuscode(HttpStatus.FOUND.value());
			rs.setMessage(" FOUND ALL FLIGHTS");
			rs.setData(fli);
		}
		return rs;
	}
	
	public ResponseStructure<List<Passengers>> getAllPassengers() {
		List<Passengers> pass = passrepo.findAll();
		ResponseStructure<List<Passengers>> rs = new ResponseStructure<List<Passengers>>();
		if(pass.isEmpty()) {
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMessage("NOT FOUND ALL PASSENGERS");
			rs.setData(null);	
		} else {
			rs.setStatuscode(HttpStatus.FOUND.value());
			rs.setMessage(" FOUND ALL PASSENGERS");
			rs.setData(pass);
		}
		return rs;
	}
	
	public ResponseStructure<List<Booking>> getAllBookings() {
		List<Booking> book = bookrepo.findAll();
		ResponseStructure<List<Booking>> rs = new ResponseStructure<List<Booking>>();
		if(book.isEmpty()) {
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMessage("NOT FOUND ALL BOOKINGS");
			rs.setData(null);	
		} else {
			rs.setStatuscode(HttpStatus.FOUND.value());
			rs.setMessage(" FOUND ALL BOOKINGS");
			rs.setData(book);
		}
		return rs;
	}
	
	public ResponseStructure<Flight> deleteById(int id) {
		Optional<Flight> fliopt = flightrepo.findById(id);
		ResponseStructure<Flight> rs = new ResponseStructure<Flight>();
		if(fliopt.isPresent()) {
			flightrepo.deleteById(id); 
			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage("FLIGHT WITH ID :"+id+"DELETED SUCESSFULLY");
			rs.setData(fliopt.get());
		} else {
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMessage("FLIGHT WITH ID :"+id+"NOT FOUND");
			rs.setData(null);
		}
		return rs;
	}

	public ResponseStructure<Passengers> updateMailandName(long phoneno, String email, String name) {
		Passengers p = passrepo.findByPhoneno(phoneno).orElseThrow(()-> new PassengerNotFoundException());
		ResponseStructure<Passengers> rs = new ResponseStructure<Passengers>();
			p.setEmail(email);
			p.setName(name);
			passrepo.save(p);
			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage("PASSENGERS UPDATED SUCESSFULLY");
			rs.setData(p);
	    	return rs;
	}
}