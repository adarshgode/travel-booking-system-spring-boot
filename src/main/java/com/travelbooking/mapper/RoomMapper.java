package com.travelbooking.mapper;

import java.util.ArrayList;
import java.util.List;

import com.travelbooking.dto.request.RoomRequestDTO;
import com.travelbooking.dto.response.RoomResponseDTO;
import com.travelbooking.entity.Hotel;
import com.travelbooking.entity.Room;

public class RoomMapper {

	public static Room convertToRoom(RoomRequestDTO req) {
		Room room = new Room();
		
		Hotel hotel = new Hotel();
        hotel.setHotelId(req.getHotelId());
        room.setHotelId(hotel);   
        room.setRoomType(req.getRoomType());
        room.setMaxGuest(req.getMaxGuest());
        room.setPricePerNight(req.getPricePerNight());
		return room;
	}
	
	public static List<RoomResponseDTO> convertToResponse(List<Room> rooms,Integer hotelId) {
		List<RoomResponseDTO> list = new ArrayList<>();
		for(Room room : rooms) {
			RoomResponseDTO dto = new RoomResponseDTO();
			dto.setRoomId(room.getRoomId());
			dto.setIsAvailable(room.getIsAvailabe());
			dto.setMaxGuest(room.getMaxGuest());
			dto.setPricePerNight(room.getPricePerNight());
			dto.setRoomType(room.getRoomType());
			dto.setHotelId(hotelId);
			list.add(dto);
		}
		return list;
		
	}
	
	public static List<RoomResponseDTO> convertToResponse(List<Room> rooms) {
		List<RoomResponseDTO> list = new ArrayList<>();
		for(Room room : rooms) {
			RoomResponseDTO dto = new RoomResponseDTO();
			dto.setRoomId(room.getRoomId());
			dto.setIsAvailable(room.getIsAvailabe());
			dto.setMaxGuest(room.getMaxGuest());
			dto.setPricePerNight(room.getPricePerNight());
			dto.setRoomType(room.getRoomType());
			list.add(dto);
		}
		return list;
		
	}
	
	public static Room convertToRoom(RoomRequestDTO req,Integer roomId) {
		Room room = new Room();
		
		Hotel hotel = new Hotel();
        hotel.setHotelId(req.getHotelId());
        room.setHotelId(hotel);   
        room.setRoomType(req.getRoomType());
        room.setMaxGuest(req.getMaxGuest());
        room.setPricePerNight(req.getPricePerNight());
        room.setRoomId(roomId);
		return room;
	}
	
	

}
