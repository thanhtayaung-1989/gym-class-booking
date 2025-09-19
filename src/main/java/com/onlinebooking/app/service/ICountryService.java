package com.onlinebooking.app.service;

import java.util.List;

import com.onlinebooking.app.dto.CountryDto;


public interface ICountryService {

	// Register country info
	public CountryDto registerCountry(CountryDto countryDto);

	// Find country by Id
	public CountryDto findCountryById(int countryId);

	// Update country info
	public CountryDto updateCountry(CountryDto countryDto);

	// Delete country info
	public int deleteCountry(int countryId);

	// Get all countries
	public List<CountryDto> getAllCountries();
	
	// Find country by code
	public CountryDto findCountryByCode(String countryCode);
}
