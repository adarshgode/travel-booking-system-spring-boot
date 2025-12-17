package com.travelbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travelbooking.entity.Packages;
import com.travelbooking.service.PackageService;

@RestController
@RequestMapping("api")
public class PackageController {
	@Autowired
	private PackageService service;
	
	@PostMapping("packages")
	public String addPackage(@RequestBody Packages pkg) {
		return service.addPackage(pkg);
	}
	
	@GetMapping("packages")
	public List<Packages> getPackages(){
		return service.getPackages();
	}
	
	@GetMapping("packages/{packageId}")
	public Packages getPackageById(@PathVariable Integer packageId) {
		return service.getPackageById(packageId);
	}
	
	@PutMapping("packages/{packageId}")
	public String updatePackageById(@RequestBody Packages pkg ,@PathVariable Integer packageId) {
		return service.updatePackageById(pkg,packageId);
	}
	
	@DeleteMapping("packages/{packageId}")
	public String deletePackage(@PathVariable Integer packageId) {
		return service.deletePackage(packageId);
	}
}
