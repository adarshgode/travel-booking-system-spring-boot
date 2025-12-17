package com.travelbooking.dto.response;

import java.time.LocalDateTime;

public class HotelResponseDTO {
	private int hotelId;
	private String name;
	private String city;
	private String address;
	private double rating;
	private String contactNumber;
	private boolean isActive;
	private LocalDateTime createdAt;
	public HotelResponseDTO(int hotelId, String name, String city, String address, double rating, String contactNumber,
			boolean isActive, LocalDateTime createdAt) {
		super();
		this.hotelId = hotelId;
		this.name = name;
		this.city = city;
		this.address = address;
		this.rating = rating;
		this.contactNumber = contactNumber;
		this.isActive = isActive;
		this.createdAt = createdAt;
	}
	public HotelResponseDTO() {
		super();
	}
	public int getHotelId() {
		return hotelId;
	}
	public void setHotelId(int hotelId) {
		this.hotelId = hotelId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public double getRating() {
		return rating;
	}
	public void setRating(double rating) {
		this.rating = rating;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	public boolean isActive() {
		return isActive;
	}
	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	@Override
	public String toString() {
		return "HotelResponseDTO [hotelId=" + hotelId + ", name=" + name + ", city=" + city + ", address=" + address
				+ ", rating=" + rating + ", contactNumber=" + contactNumber + ", isActive=" + isActive + ", createdAt="
				+ createdAt + "]";
	}
	
	
}
