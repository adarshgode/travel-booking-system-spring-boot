package com.travelbooking.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.travelbooking.entity.Hotel;
import com.travelbooking.entity.Room;

@Repository
public class RoomRepository extends RepositoryBase {

	public boolean addRoom(Room room) { 
		getSession().save(room);
		return true;
	}

	public List<Room> getRoomsByHotel(Integer hotelId) {
		Hotel hotel = getSession().get(Hotel.class, hotelId);
		Session session = getSession();
		return session.createCriteria(Room.class).add(Restrictions.eq("hotelId", hotel)).list();
	}

	public Boolean updateRoom( Room room,Integer roomId) {
		Room oldRoom = getSession().get(Room.class, roomId);
		if(oldRoom == null) return false;
		oldRoom.setHotelId(room.getHotelId());
		oldRoom.setIsAvailabe(room.getIsAvailabe());
		oldRoom.setMaxGuest(room.getMaxGuest());
		oldRoom.setPricePerNight(room.getPricePerNight());
		oldRoom.setRoomType(room.getRoomType());
		getSession().update(oldRoom);
		return true;
	}

	public Boolean deleteRoom(Integer roomId) {
		Room room = getSession().get(Room.class, roomId);
		if(room == null ) return false;
		getSession().delete(room);
		return true;
	}

	public Room getRoomById(Integer roomId) {
		return getSession().get(Room.class, roomId);
	}

	public Boolean updateRoomAvaibalitySatus(boolean status, Integer roomId) {
		if (roomId == null) return false;

	    int rowsUpdated = getSession()
	        .createQuery(
	            "update Room r set r.isAvailabe = :status where r.roomId = :roomId"
	        )
	        .setParameter("status", status)
	        .setParameter("roomId", roomId)
	        .executeUpdate();

	    return rowsUpdated > 0;
	}

	public List<Room> getFilterRooms(Double minPrice, Double maxPrice) {
		return getSession().createCriteria(Room.class).add(Restrictions.between("pricePerNight", minPrice, maxPrice))
				.addOrder(Order.asc("pricePerNight"))
				.list()
				;
	}
	
}
