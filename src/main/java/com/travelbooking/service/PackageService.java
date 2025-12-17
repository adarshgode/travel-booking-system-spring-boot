package com.travelbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.travelbooking.entity.Packages;
import com.travelbooking.repository.PackageRepository;

@Service
@Transactional
public class PackageService {
	
	@Autowired
	PackageRepository repository;

	public String addPackage(Packages pkg) {
		Boolean b = repository.addPackage(pkg);
		return b ? "Package Saved" : "Package Not Saved";
	}

	public List<Packages> getPackages() {
		return repository.getPackages();
	}

	public Packages getPackageById(Integer packageId) {
		return repository.getPackageById(packageId);
	}

	public String updatePackageById(Packages pkg, Integer packageId) {
		return repository.updatePackageById(pkg,packageId) ? "Package Update" : "Package Not Update";
	}

	public String deletePackage(Integer packageId) {
		return repository.deletePackage(packageId) ? "Package Deleted" : "Package not deleteds";
	}
	

}
