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

import com.travelbooking.dto.request.RoomRequestDTO;
import com.travelbooking.dto.response.RoomResponseDTO;
import com.travelbooking.entity.Room;
import com.travelbooking.service.RoomService;

@RestController
@RequestMapping("api")
public class RoomController {
	@Autowired
	private RoomService service;
	
	@PostMapping("rooms")
	public String addRoom(@RequestBody RoomRequestDTO req) {
		return service.addRoom(req);
	}
	
	@GetMapping("rooms/hotel/{hotelId}")
	public List<RoomResponseDTO> getRoomsByHotel(@PathVariable Integer hotelId){
		return service.getRoomsByHotel(hotelId);
	}
	
	@PutMapping("rooms/{roomId}")
	public String updateRoom( @RequestBody RoomRequestDTO dto,@PathVariable Integer roomId) {
		return service.updateRoom(dto,roomId);
	}
	
	@DeleteMapping("rooms/{roomId}")
	public String deleteRoom(@PathVariable String roomId) {
		return service.deleteRoom(roomId);
	}
	
	@GetMapping("rooms/filter")
	public List<RoomResponseDTO> getFilterRooms(@RequestParam Double minPrice ,
			@RequestParam Double maxPrice){
		return service.getFilterRooms(minPrice,maxPrice);
		
	}
	
}
