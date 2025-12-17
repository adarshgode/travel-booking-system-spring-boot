package com.travelbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travelbooking.dto.request.BookingRequestDTO;
import com.travelbooking.dto.response.BookingResponseDTO;
import com.travelbooking.service.BookingService;

@RestController
@RequestMapping("api")
public class BookingController {
	@Autowired
	BookingService service;
	
	@PostMapping("bookings")
	public String addBooking(@RequestBody BookingRequestDTO req) {
		return service.addBooking(req);
	}
	
	@GetMapping("bookings/{bookingId}")
	public BookingResponseDTO getBookingDetails(@PathVariable Integer bookingId) {
		return service.getBookingDetails(bookingId);
	}
	
	@GetMapping("bookings")
	public List<BookingResponseDTO> getAllBookings(){
		return service.getAllBookings();
	}
	
	@PutMapping("bookings/{bookingId}")
	public String updateBoooking(@RequestBody BookingRequestDTO req,@PathVariable Integer bookingId) {
		return service.updateBooking(req,bookingId);
	}
}
