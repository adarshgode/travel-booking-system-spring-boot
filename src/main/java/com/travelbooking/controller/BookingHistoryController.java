package com.travelbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.travelbooking.entity.Booking;
import com.travelbooking.service.BookingHistoryService;

@RestController
@RequestMapping("api")
public class BookingHistoryController {
	@Autowired
	private BookingHistoryService service;
	
	@GetMapping("bookings/history")
	public List<Booking> getHistory(@RequestParam String customerName){
		return service.getHistory(customerName);
	}
}
