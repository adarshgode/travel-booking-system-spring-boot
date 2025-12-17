package com.travelbooking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travelbooking.service.BookingCancelationService;

@RestController
@RequestMapping("api")
public class BookingCancelationController {
	@Autowired
	BookingCancelationService service;
	
	@PutMapping("bookings/{bookingId}/cancel")
	public String bookingCancel(@PathVariable Integer bookingId) {
		return service.bookingCancel(bookingId);
	}
}
