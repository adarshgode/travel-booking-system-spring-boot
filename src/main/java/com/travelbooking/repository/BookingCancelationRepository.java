package com.travelbooking.repository;

import org.springframework.stereotype.Repository;

import com.travelbooking.entity.Booking;
import com.travelbooking.enums.BookingStatus;

@Repository
public class BookingCancelationRepository extends RepositoryBase {

	public boolean bookingCancel(Integer bookingId) {
		Booking b = getSession().get(Booking.class,bookingId);
		if(b == null) return false;
		 b.setBookingStatus(BookingStatus.CANCELLED);
		return true;
	}

}
