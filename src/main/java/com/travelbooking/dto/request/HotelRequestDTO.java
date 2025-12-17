package com.travelbooking.dto.request;

public class HotelRequestDTO {
	private String name;
    private String city;
    private String address;
    private double rating;
    private String contactNumber;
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
	@Override
	public String toString() {
		return "HotelRequestDTO [name=" + name + ", city=" + city + ", address=" + address + ", rating=" + rating
				+ ", contactNumber=" + contactNumber + "]";
	}
	public HotelRequestDTO(String name, String city, String address, double rating, String contactNumber) {
		super();
		this.name = name;
		this.city = city;
		this.address = address;
		this.rating = rating;
		this.contactNumber = contactNumber;
	}
	public HotelRequestDTO() {
		super();
	}
    
    
	
}
