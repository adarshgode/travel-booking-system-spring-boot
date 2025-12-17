package com.travelbooking.repository;

import java.util.List;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.travelbooking.entity.Booking;

@Repository
public class BookingHistoryRepository extends RepositoryBase{
	
	public List<Booking> getHistory(String customerName) {
		return getSession().createCriteria(Booking.class).add(Restrictions.eq("customerName", customerName))
				.addOrder(Order.desc("checkInDate"))
				.list();
	}

}
