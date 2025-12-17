package com.travelbooking.dto.response;

import com.travelbooking.enums.RoomType;

public class RoomResponseDTO { 
	private Integer roomId;
	private Integer hotelId;
	private RoomType roomType;
	private Double pricePerNight;
	private Boolean isAvailable;
	private Integer maxGuest;
	public Integer getRoomId() {
		return roomId;
	}
	public void setRoomId(Integer roomId) {
		this.roomId = roomId;
	}
	public Integer getHotelId() {
		return hotelId;
	}
	public void setHotelId(Integer hotelId) {
		this.hotelId = hotelId;
	}
	public RoomType getRoomType() {
		return roomType;
	}
	public void setRoomType(RoomType roomType) {
		this.roomType = roomType;
	}
	public Double getPricePerNight() {
		return pricePerNight;
	}
	public void setPricePerNight(Double pricePerNight) {
		this.pricePerNight = pricePerNight;
	}
	public Boolean getIsAvailable() {
		return isAvailable;
	}
	public void setIsAvailable(Boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	public Integer getMaxGuest() {
		return maxGuest;
	}
	public void setMaxGuest(Integer maxGuest) {
		this.maxGuest = maxGuest;
	}
	@Override
	public String toString() {
		return "RoomRequestDTO [roomId=" + roomId + ", hotelId=" + hotelId + ", roomType=" + roomType
				+ ", pricePerNight=" + pricePerNight + ", isAvailable=" + isAvailable + ", maxGuest=" + maxGuest + "]";
	}
	public RoomResponseDTO(Integer roomId, Integer hotelId, RoomType roomType, Double pricePerNight, Boolean isAvailable,
			Integer maxGuest) {
		super();
		this.roomId = roomId;
		this.hotelId = hotelId;
		this.roomType = roomType;
		this.pricePerNight = pricePerNight;
		this.isAvailable = isAvailable;
		this.maxGuest = maxGuest;
	}
	public RoomResponseDTO() {
		super();
	}
	
	
}

