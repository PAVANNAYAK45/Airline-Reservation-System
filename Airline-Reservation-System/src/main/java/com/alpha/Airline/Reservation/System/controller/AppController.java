package com.alpha.Airline.Reservation.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.Airline.Reservation.System.dto.ResponseStructure;
import com.alpha.Airline.Reservation.System.entity.Booking;
import com.alpha.Airline.Reservation.System.entity.Flight;
import com.alpha.Airline.Reservation.System.entity.Passengers;
import com.alpha.Airline.Reservation.System.service.AppService;

@RestController
public class AppController {

    @Autowired
    private AppService appService;
   
    
    //  We need to save our data into our database by using the POST method
    @PostMapping("/saveflights")
    public void addFlights(@RequestBody Flight f) {
        appService.saveFlights(f);
    }
    
    @PostMapping("/savepassengers")
    public void savePassenger(@RequestBody Passengers p) {
        appService.savePassenger(p);
    }
    
    @PostMapping("/addbookings")
    public void addBookings(@RequestBody Booking b) {
    	appService.saveBookings(b);
    }
    
    
    // This mapping is used to GET the objects from the DB. We use the GET method by using DATA TYPES.
    
    @GetMapping("/findflights")
    public ResponseStructure<Flight> findFlight(@RequestParam int id) {
    	return appService.findFlight(id);
    }
    
    @GetMapping("/findpassengers")
    public ResponseStructure<Passengers> findPassengers(@RequestParam long phoneno) {
    	return appService.findByPhone(phoneno);
    }
    
    @GetMapping("/findbookings")
    public ResponseStructure<Booking> findBookings(@RequestParam long phoneno) {
    	return appService.findBookingsByPhoneno(phoneno);
    }
    
    
    
    // This mapping is used to GET all the objects from the DB. We use the GET method. Without any KEYS AND VALUES

    
    @GetMapping("/getallflights")
    public ResponseStructure<List<Flight>> getAllFlights() {
        return appService.getAllFlights();
    }
    
    @GetMapping("/getallpassengers")
    public ResponseStructure<List<Passengers>> getAllpassengers() {
    	return appService.getAllPassengers();
    }
    
    @GetMapping("/getallbookings")
    public ResponseStructure<List<Booking>> getAllBookings() {
    	return appService.getAllBookings();
    }
    
    
    //PATCH METHOD:-  We use this method to update our details, which are present in our DATABASE
    
    @PatchMapping("/updatedetails")
    public ResponseStructure<Passengers> updateMailandName(@RequestParam long phoneno,@RequestParam String email,@RequestParam String name) {
    	return appService.updateMailandName(phoneno,email,name);
    } 
    
    
    // This method is used to delete the objects from the DATABASE. By using DATATYPES.
    
    
    @DeleteMapping("/deleteflight")
    public void deleteFlights(@RequestParam int id) {
    	appService.deleteById(id);
    }
}



















