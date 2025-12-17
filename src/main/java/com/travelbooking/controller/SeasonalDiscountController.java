package com.travelbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travelbooking.entity.SeasonalDiscount;
import com.travelbooking.service.SesonalDiscountService;

@RestController
@RequestMapping("api")
public class SeasonalDiscountController {
	@Autowired
	private SesonalDiscountService service;
	
	@PostMapping("discounts")
	public String addDiscount(@RequestBody SeasonalDiscount discount) {
		return service.addDiscount(discount);
	}
	
	@GetMapping("discounts/active")
	public List<SeasonalDiscount> getActiveDiscounts(){
		return service.getActiveDiscounts();
	}
}
