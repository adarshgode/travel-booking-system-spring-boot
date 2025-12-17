package com.travelbooking.service;

import java.time.LocalDate;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travelbooking.entity.SeasonalDiscount;
import com.travelbooking.repository.SeasonalDiscountRepository;

@Service
@Transactional
public class SesonalDiscountService {
	@Autowired
	private SeasonalDiscountRepository repository;

	public String addDiscount(SeasonalDiscount discount) {
		return repository.addDiscount(discount) ? "Discount Saved" : "Discount Not Saved";
	}

	public List<SeasonalDiscount> getActiveDiscounts() {
		LocalDate today = LocalDate.now();
		return repository.getActiveDiscounts(today);
	}

}
