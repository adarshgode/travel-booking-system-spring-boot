package com.travelbooking.repository;

import org.springframework.stereotype.Repository;

import com.travelbooking.entity.PackageBooking;


@Repository
public class PackageBookingRepository extends RepositoryBase{

	public Boolean bookPackage(PackageBooking pkg) {
		 getSession().save(pkg);
		 return true;
	}
	
}
