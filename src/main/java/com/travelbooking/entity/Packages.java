package com.travelbooking.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import org.hibernate.annotations.Check;

@Entity
@Check(constraints = "price > 0")
public class Packages {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer packageId;
	
	@Column(nullable = false, unique = true)
	private String packageName;
	private String destination;
	private Integer drationDays;
	
	@Column(nullable = false)
	private Double price;
	private String description;
	private Boolean isActive = true;
	public Integer getPackageId() {
		return packageId;
	}
	public void setPackageId(Integer packageId) {
		this.packageId = packageId;
	}
	public String getPackageName() {
		return packageName;
	}
	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public Integer getDrationDays() {
		return drationDays;
	}
	public void setDrationDays(Integer drationDays) {
		this.drationDays = drationDays;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Boolean getIsActive() {
		return isActive;
	}
	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}
	
	public Packages(Integer packageId) {
	    this.packageId = packageId;
	}
	
	public Packages( ) {
	}
	
}
