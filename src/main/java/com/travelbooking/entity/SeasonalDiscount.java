package com.travelbooking.entity;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import com.travelbooking.enums.ApplicableType;

@Entity
public class SeasonalDiscount {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer discountId;
	
	private String seasonName;
	private Double discountPercentage;
	private LocalDate startDate;
	private LocalDate endDate;
	private ApplicableType applicableType;
	public Integer getDiscountId() {
		return discountId;
	}
	public void setDiscountId(Integer discountId) {
		this.discountId = discountId;
	}
	public String getSeasonName() {
		return seasonName;
	}
	public void setSeasonName(String seasonName) {
		this.seasonName = seasonName;
	}
	public Double getDiscountPercentage() {
		return discountPercentage;
	}
	public void setDiscountPercentage(Double discountPercentage) {
		this.discountPercentage = discountPercentage;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public ApplicableType getApplicableType() {
		return applicableType;
	}
	public void setApplicableType(ApplicableType applicableType) {
		this.applicableType = applicableType;
	}
	
	
	
}
