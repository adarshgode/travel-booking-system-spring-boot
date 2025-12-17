package com.travelbooking.repository;



import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.travelbooking.dto.request.HotelRequestDTO;
import com.travelbooking.entity.Hotel;

@Repository
public class HotelRepository extends RepositoryBase{

	public void addHotel(Hotel entity) {
		getSession().save(entity);
	}

	public List<Hotel> getHotels() {
		return getSession().createCriteria(Hotel.class).list();
	}

	public Hotel getHotelById(int hotelId) {
		return getSession().get(Hotel.class, hotelId);
	}

	public Hotel updateHotel(HotelRequestDTO req, int hotelId) {
		Hotel oldHotel = getSession().get(Hotel.class, hotelId);
		oldHotel.setName(req.getName());
		oldHotel.setAddress(req.getAddress());
		oldHotel.setCity(req.getCity());
		oldHotel.setContactNumber(req.getContactNumber());
		oldHotel.setRating(req.getRating());
		getSession().save(oldHotel);
		return oldHotel;
	}

	public boolean deleteHotel(int hotelId) {
		Hotel hotel = getSession().get(Hotel.class,hotelId);
		if(hotel == null) return false;
		hotel.setActive(false);
		getSession().update(hotel);
		return true;
	}

	public List<Hotel> searchHotelByCity(String city) {
		return getSession().createCriteria(Hotel.class).add(Restrictions.eq("city", city)).list();
	}
}
