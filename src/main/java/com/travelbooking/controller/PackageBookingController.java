package com.travelbooking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travelbooking.entity.PackageBooking;
import com.travelbooking.service.PackageBookingService;

@RestController
@RequestMapping("api")
@Transactional
public class PackageBookingController {
	@Autowired
	private PackageBookingService service;
	
	@PostMapping("package-bookings")
	public String bookPackage(@RequestBody PackageBooking pkg) {
		return service.bookPackage(pkg);
	}
}
