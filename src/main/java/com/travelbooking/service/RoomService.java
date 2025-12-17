package com.travelbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.travelbooking.dto.request.RoomRequestDTO;
import com.travelbooking.dto.response.RoomResponseDTO;
import com.travelbooking.entity.Room;
import com.travelbooking.mapper.RoomMapper;
import com.travelbooking.repository.RoomRepository;

@Service
@Transactional
public class RoomService {
	@Autowired
	private RoomRepository repository;

	
	public String addRoom(RoomRequestDTO req) {
		Room room = RoomMapper.convertToRoom(req);
		System.out.println(room);
		boolean b = repository.addRoom(room);
		return b ? "Room Data Saved" : "Room Data Not Saved";
	}

	public List<RoomResponseDTO> getRoomsByHotel(Integer hotelId) {
		List<Room> rooms = repository.getRoomsByHotel(hotelId);
		return RoomMapper.convertToResponse(rooms,hotelId);
	}

	public String updateRoom( RoomRequestDTO dto,Integer roomId) {
		Room room = RoomMapper.convertToRoom(dto,roomId);
		if(room == null) return "Not Update Room";
		return repository.updateRoom(room,roomId) ? "Room Updated Successfully":" Room Not Updated";
	}


	public String deleteRoom(String roomId) {
		return repository.deleteRoom(Integer.parseInt(roomId)) ? "Room Deleted" : "Room Not Deleted";
	}

	public List<RoomResponseDTO> getFilterRooms(Double minPrice, Double maxPrice) {
		if(minPrice >= maxPrice) return null;
		List<Room> list = repository.getFilterRooms(minPrice,maxPrice);
		return RoomMapper.convertToResponse(list);
		
	}
	
	
	
}
