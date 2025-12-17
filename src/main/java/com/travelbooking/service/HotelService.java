package com.travelbooking.service;


import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travelbooking.dto.request.HotelRequestDTO;
import com.travelbooking.dto.response.HotelResponseDTO;
import com.travelbooking.entity.Hotel;
import com.travelbooking.mapper.HotelMapper;
import com.travelbooking.repository.HotelRepository;

@Service
@Transactional
public class HotelService {
	@Autowired
	HotelRepository repository;

	public String addHotel(HotelRequestDTO hotelDTO) {
		repository.addHotel(HotelMapper.toEntity(hotelDTO));
		return "Data Stored Successfully";
	}

	public List<HotelResponseDTO> getHotels() {
		List<Hotel> list = repository.getHotels();
		List<HotelResponseDTO> resp = new ArrayList<>();
		for(Hotel hotel : list) {
			resp.add(HotelMapper.toResponseDTD(hotel));
		}
		return resp;
	}

	public HotelResponseDTO getHotelById(int hotelId) {
		Hotel hotel = repository.getHotelById(hotelId);
		return HotelMapper.toResponseDTD(hotel);
	}

	public HotelResponseDTO updateHotel(HotelRequestDTO req,int hotelId) {
		Hotel hotel = repository.updateHotel(req, hotelId);
		return HotelMapper.toResponseDTD(hotel);
	}

	public String deleteHotel(int hotelId) {
		if(repository.deleteHotel(hotelId)) return "Hotel Deleted Successfully";
		return "Hotel Deletion Failed...";
	}

	public List<Hotel> searchHootelByCity(String city) {
		if(city == null) return null;
		return repository.searchHotelByCity(city);
	}
}
