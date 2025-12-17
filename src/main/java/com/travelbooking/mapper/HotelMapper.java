package com.travelbooking.mapper;

import com.travelbooking.dto.request.HotelRequestDTO;
import com.travelbooking.dto.response.HotelResponseDTO;
import com.travelbooking.entity.Hotel;

public class HotelMapper {
	public static Hotel toEntity(HotelRequestDTO dto) {
		if(dto == null) return null;
	    Hotel hotel = new Hotel();
	    hotel.setName(dto.getName());
	    hotel.setCity(dto.getCity());
	    hotel.setAddress(dto.getAddress());
	    hotel.setRating(dto.getRating());
	    hotel.setContactNumber(dto.getContactNumber());
	    return hotel;
	}
	
	public static HotelResponseDTO toResponseDTD(Hotel hotel) {
		if(hotel == null) return null;
		HotelResponseDTO resp = new HotelResponseDTO();
		resp.setHotelId(hotel.getHotelId());
		resp.setName(hotel.getName());
		resp.setCity(hotel.getCity());
		resp.setActive(hotel.isActive());
		resp.setAddress(hotel.getAddress());
		resp.setContactNumber(hotel.getContactNumber());
		resp.setCreatedAt(hotel.getCreatedAt());
		resp.setRating(hotel.getRating());
		return resp;
	}
	
}
