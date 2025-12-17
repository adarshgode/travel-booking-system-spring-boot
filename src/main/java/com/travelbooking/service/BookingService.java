package com.travelbooking.service;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travelbooking.dto.request.BookingRequestDTO;
import com.travelbooking.dto.response.BookingResponseDTO;
import com.travelbooking.entity.Booking;
import com.travelbooking.entity.Hotel;
import com.travelbooking.entity.Room;
import com.travelbooking.mapper.BookingMapper;
import com.travelbooking.repository.BookingRepository;
import com.travelbooking.repository.HotelRepository;
import com.travelbooking.repository.RoomRepository;

@Service
@Transactional
public class BookingService {
	@Autowired
	BookingRepository repository;
	
	@Autowired
	HotelRepository hotelRepo;
	
	@Autowired
	RoomRepository roomRepo;

	public String addBooking(BookingRequestDTO req) {
		Room room = roomRepo.getRoomById(req.getRoomId());
		Hotel hotel = hotelRepo.getHotelById(req.getHotelId());
		
		if(hotel == null || room == null) return "Room Not Booked Because Room or Hotel Is Not Valid or Room was already Booked";
		else if(!room.getIsAvailabe() ) {
			Booking lastBooking = repository
			        .getBookingByRoomLastCheckoutDate(room.getRoomId());
			
			if (lastBooking != null) {

			    LocalDate lastCheckout = lastBooking.getCheckOutDate();
			    LocalDate newCheckIn   = req.getCheckInDate();

			    if (newCheckIn.isBefore(lastCheckout)) {
			        return "Room is not available for selected dates";
			    }
			}
		}
		
		Double totalBill = 0.0;
		if(req.getTotalAmount() == null) {
			LocalDate checkInDate = req.getCheckInDate();
			LocalDate checkOutDate = req.getCheckOutDate();
			Period period = Period.between(checkInDate, checkOutDate);
			int stayDays = period.getDays();
			totalBill = stayDays * room.getPricePerNight();
			req.setTotalAmount(totalBill);
		}
		
		

		
		Booking book = BookingMapper.convertToBooking(req, room, hotel);
		Boolean bool =  repository.addBooking(book,room,hotel) ;
		boolean isStatusUpdate= false;
		if(bool) {
			room.setIsAvailabe(false);
			isStatusUpdate = roomRepo.updateRoomAvaibalitySatus(false,room.getRoomId());
		}
		return ( bool && isStatusUpdate) ? "Room Booked , Total Bill " + totalBill : "Room Not Booked";
		
	}

	public BookingResponseDTO getBookingDetails(Integer bookingId) {
		Booking b = repository.getBookingDetails(bookingId);
		return BookingMapper.convertToDTO(b);
	}

	public List<BookingResponseDTO> getAllBookings() {
		List<Booking> list = repository.getAllBookings();
		List<BookingResponseDTO> resp = new ArrayList<>();
		for(Booking b : list) {
			resp.add(BookingMapper.convertToDTO(b));
		}
		return resp;
	}

	public String updateBooking(BookingRequestDTO req,Integer bookingId) {
		Room room = roomRepo.getRoomById(req.getRoomId());
		Hotel hotel = hotelRepo.getHotelById(req.getHotelId());
		if(room == null || hotel == null) return "Not updated";
		Boolean b = repository.updateBooking(BookingMapper.convertToBooking(req, room, hotel), bookingId);
		return b ? "Updated" : "Not Updated";
	}
}
