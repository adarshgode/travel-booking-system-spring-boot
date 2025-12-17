package com.travelbooking.dto.response;

import java.time.LocalDate;
import com.travelbooking.enums.BookingStatus;

public class BookingResponseDTO {
	
	private Integer bookingId;

	private Integer hotelId;

	private Integer roomId;
	
	private String customerName;
	private LocalDate checkInDate;
	
	private LocalDate checkOutDate;
	
	private double totalAmount;
	private BookingStatus bookingStatus;
	
	public Integer getBookingId() {
		return bookingId;
	}
	public void setBookingId(Integer bookingId) {
		this.bookingId = bookingId;
	}
	public Integer getHotelId() {
		return hotelId;
	}
	public void setHotelId(Integer hotelId) {
		this.hotelId = hotelId;
	}
	public Integer getRoomId() {
		return roomId;
	}
	public void setRoomId(Integer roomId) {
		this.roomId = roomId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public LocalDate getCheckInDate() {
		return checkInDate;
	}
	public void setCheckInDate(LocalDate checkInDate) {
		this.checkInDate = checkInDate;
	}
	public LocalDate getCheckOutDate() {
		return checkOutDate;
	}
	public void setCheckOutDate(LocalDate checkOutDate) {
		this.checkOutDate = checkOutDate;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public BookingStatus getBookingStatus() {
		return bookingStatus;
	}
	public void setBookingStatus(BookingStatus bookingStatus) {
		this.bookingStatus = bookingStatus;
	}
	@Override
	public String toString() {
		return "Booking [bookingId=" + bookingId + ", hotelId=" + hotelId + ", roomId=" + roomId + ", customerName="
				+ customerName + ", checkInDate=" + checkInDate + ", checkOutDate=" + checkOutDate + ", totalAmount="
				+ totalAmount + ", bookingStatus=" + bookingStatus + "]";
	}
	
	
}
