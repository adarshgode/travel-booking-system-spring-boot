package com.travelbooking.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.travelbooking.dto.request.HotelRequestDTO;
import com.travelbooking.dto.response.HotelResponseDTO;
import com.travelbooking.entity.Hotel;
import com.travelbooking.service.HotelService;

@RestController
@RequestMapping("api")
public class HotelController {
	@Autowired
	HotelService service;
	
	@PostMapping("hotels")
	public String addHotel(@RequestBody HotelRequestDTO hotelDTO) {
		return service.addHotel(hotelDTO);
	}
	
	@GetMapping("hotels")
	public List<HotelResponseDTO> getHotels() {
		return service.getHotels();
	}
	
	@GetMapping("hotels/{hotelId}")
	public HotelResponseDTO getHotelBById(@PathVariable int hotelId) {
		return service.getHotelById(hotelId);
	}
	
	@PutMapping("hotels/{hotelId}")
	public HotelResponseDTO updateHotel(@RequestBody HotelRequestDTO req, @PathVariable int hotelId) {
		return service.updateHotel(req, hotelId);
	}
	
	@DeleteMapping("hotels/{hotelId}")
	public String deleteHotel(@PathVariable int hotelId) {
		return service.deleteHotel(hotelId);
	}
	
	//CityWise Hotel Search Api
	@GetMapping("hotels/search")
	public List<Hotel> searchHotelsByCity(@RequestParam String city) {
		return service.searchHootelByCity(city);
	}
}


