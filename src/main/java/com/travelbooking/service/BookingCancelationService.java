package com.travelbooking.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travelbooking.repository.BookingCancelationRepository;

@Service
@Transactional
public class BookingCancelationService {
	@Autowired
	BookingCancelationRepository repository;

	public String bookingCancel(Integer bookingId) {
		return repository.bookingCancel(bookingId) ? "Booking Cancel" :"Booking Not Cancel";
	}

}
