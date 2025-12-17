package com.travelbooking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travelbooking.entity.PackageBooking;
import com.travelbooking.entity.Packages;
import com.travelbooking.repository.PackageBookingRepository;
import com.travelbooking.repository.PackageRepository;

@Service
public class PackageBookingService {
	@Autowired
	private PackageBookingRepository repository;
	
	@Autowired
	private PackageRepository pkgRepo;
	
	public String bookPackage(PackageBooking pkg) {
		Packages p = pkgRepo.getPackageById(pkg.getPackageId().getPackageId());
		if(!p.getIsActive()) return "Package is Inactive";
		pkg.setTotalAmount(pkg.getNumberOfPersons() * p.getPrice());
		Boolean b = repository.bookPackage(pkg);
		return b ? "Package Booked" : "Package Not Booked";
	}
	
}
