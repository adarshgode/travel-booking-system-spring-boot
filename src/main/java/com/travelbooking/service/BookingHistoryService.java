package com.travelbooking.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travelbooking.entity.Booking;
import com.travelbooking.repository.BookingHistoryRepository;

@Service
@Transactional
public class BookingHistoryService {
	
	@Autowired
	private BookingHistoryRepository repository;
	
	public List<Booking> getHistory(String customerName) {
		return repository.getHistory(customerName);
	}

}
