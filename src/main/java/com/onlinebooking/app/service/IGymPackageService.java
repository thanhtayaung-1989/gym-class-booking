package com.onlinebooking.app.service;

import java.util.List;
import com.onlinebooking.app.dto.GymPackageDto;


public interface IGymPackageService {

	// Register gym package info
	public GymPackageDto registerGymPackages(GymPackageDto gymPackageDto);
	
	// Find gym package dto by package id
	public GymPackageDto findByGymPackageId(int gymPackageId);

	// Find gym package by Id
	public List<GymPackageDto> findPackagesByCountryCode(String countryCode);

	// Update gym package info
	public GymPackageDto updateGymPackages(GymPackageDto gymPackageDto);

	// Delete gym package info
	public int deleteGymPackages(int gymPackageId);

	// Get all gym packages
	public List<GymPackageDto> getAllGymPackages();
	
}
