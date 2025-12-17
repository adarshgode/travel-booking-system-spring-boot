package com.travelbooking.repository;

import java.util.List;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.travelbooking.dto.request.BookingRequestDTO;
import com.travelbooking.entity.Booking;
import com.travelbooking.entity.Hotel;
import com.travelbooking.entity.Room;
import com.travelbooking.enums.BookingStatus;

@Repository
public class BookingRepository extends RepositoryBase{

	public boolean addBooking(Booking book, Room room, Hotel hotel) {
		if(room == null || hotel == null) {
			return false;
		}
		getSession().save(book);
		return true;
	}

	public Booking getBookingDetails(Integer bookingId) {
		return getSession().get(Booking.class, bookingId);
	}

	public List<Booking> getAllBookings() {
		return getSession().createCriteria(Booking.class).list();
	}

	public Booking getBookingByRoomLastCheckoutDate(Integer roomId) {
		return (Booking) getSession().createCriteria(Booking.class).add(Restrictions.eq("roomId.roomId",roomId))
		.addOrder(Order.desc("checkOutDate")).list().get(0);
	}

	public Boolean updateBooking(Booking booking,Integer bookingId) {
		Booking oldBook = getSession().get(Booking.class,bookingId);
		
		if(oldBook == null) return false;
		
		if (booking.getCustomerName() != null)
		    oldBook.setCustomerName(booking.getCustomerName());

		if (booking.getTotalAmount() != 0)
		    oldBook.setTotalAmount(booking.getTotalAmount());

		if (booking.getCheckInDate() != null)
		    oldBook.setCheckInDate(booking.getCheckInDate());

		if (booking.getCheckOutDate() != null)
		    oldBook.setCheckOutDate(booking.getCheckOutDate());

		if (booking.getRoomId() != null)
		    oldBook.setRoomId(booking.getRoomId());

		if (booking.getHotelId() != null)
		    oldBook.setHotelId(booking.getHotelId());

		if (booking.getBookingStatus() != null)
		    oldBook.setBookingStatus(booking.getBookingStatus());
		
		if(booking.getBookingStatus().equals(BookingStatus.CANCELLED))
			oldBook.setTotalAmount(0.0);

//		getSession().update(oldBook);
		return true;
	}
	
}
