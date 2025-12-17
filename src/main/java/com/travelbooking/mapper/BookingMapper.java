package com.travelbooking.mapper;

import com.travelbooking.dto.request.BookingRequestDTO;
import com.travelbooking.dto.response.BookingResponseDTO;
import com.travelbooking.entity.Booking;
import com.travelbooking.entity.Hotel;
import com.travelbooking.entity.Room;

public class BookingMapper {
	public static Booking convertToBooking(BookingRequestDTO dto,Room roomId,Hotel hotelId) {
		Booking book = new Booking();
		book.setCustomerName(dto.getCustomerName());
		book.setTotalAmount(dto.getTotalAmount());
		book.setCheckOutDate(dto.getCheckOutDate());
		book.setCheckInDate(dto.getCheckInDate());
		book.setRoomId(roomId);
		book.setHotelId(hotelId);
		book.setBookingStatus(dto.getBookingStatus());
		return book;
	}
	

	public static BookingResponseDTO convertToDTO(Booking b) {
		BookingResponseDTO dto = new BookingResponseDTO();
		dto.setBookingId(b.getBookingId());
		dto.setBookingStatus(b.getBookingStatus());
		dto.setCheckInDate(b.getCheckInDate());
		dto.setCheckOutDate(b.getCheckOutDate());
		dto.setCustomerName(b.getCustomerName());
		dto.setHotelId(b.getHotelId().getHotelId());
		dto.setRoomId(b.getRoomId().getRoomId());
		dto.setTotalAmount(b.getTotalAmount());
		return dto;
	}
}
