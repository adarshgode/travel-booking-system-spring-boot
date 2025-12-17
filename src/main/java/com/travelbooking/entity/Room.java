package com.travelbooking.entity;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import org.hibernate.annotations.Check;

import com.travelbooking.enums.RoomType;

@Entity
@Check(constraints = "pricePerNight > 0")
public class Room {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer roomId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name ="hotelId" , nullable = false)
	private Hotel hotelId;
	
	@Enumerated(EnumType.STRING)
	private RoomType roomType;
	private Double pricePerNight;
	private Boolean isAvailabe = true;
	private Integer maxGuest = 1;
	
	public Integer getRoomId() {
		return roomId;
	}
	public void setRoomId(Integer roomId) {
		this.roomId = roomId;
	}
	public Hotel getHotelId() {
		return hotelId;
	}
	public void setHotelId(Hotel hotelId) {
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
	public Boolean getIsAvailabe() {
		return isAvailabe;
	}
	public void setIsAvailabe(Boolean isAvailabe) {
		this.isAvailabe = isAvailabe;
	}
	public Integer getMaxGuest() {
		return maxGuest;
	}
	public void setMaxGuest(Integer maxGuest) {
		this.maxGuest = maxGuest;
	}
	@Override
	public String toString() {
		return "Room [roomId=" + roomId + ", hotelId=" + hotelId + ", hotelType=" + roomType + ", pricePerNight="
				+ pricePerNight + ", isAvailabe=" + isAvailabe + ", maxGuest=" + maxGuest + "]";
	}
	public Room(Integer roomId, Hotel hotelId, RoomType hotelType, Double pricePerNight, Boolean isAvailabe,
			Integer maxGuest) {
		super();
		this.roomId = roomId;
		this.hotelId = hotelId;
		this.roomType = hotelType;
		this.pricePerNight = pricePerNight;
		this.isAvailabe = isAvailabe;
		this.maxGuest = maxGuest;
	}
	public Room() {
		super();
	}
	
}
