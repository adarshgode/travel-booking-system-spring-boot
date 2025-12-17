package com.travelbooking.entity;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class PackageBooking {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer packageBookingId;
	
	@ManyToOne
	private Packages packageId;
	
	private String customerName;
	
	private LocalDate travelDate;
	private Integer numberOfPersons;
	private Double totalAmount;
	
	public Integer getPackageBookingId() {
		return packageBookingId;
	}
	public void setPackageBookingId(Integer packageBookingId) {
		this.packageBookingId = packageBookingId;
	}
	public Packages getPackageId() {
		return packageId;
	}
	public void setPackageId(Packages packageId) {
		this.packageId = packageId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public LocalDate getTravelDate() {
		return travelDate;
	}
	public void setTravelDate(LocalDate travelDate) {
		this.travelDate = travelDate;
	}
	public Integer getNumberOfPersons() {
		return numberOfPersons;
	}
	public void setNumberOfPersons(Integer numberOfPersons) {
		this.numberOfPersons = numberOfPersons;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	
	
}
