package com.onlinebooking.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.onlinebooking.app.dto.CountryDto;
import com.onlinebooking.app.request.CountryRegistrationRequest;
import com.onlinebooking.app.request.CountryUpdateRequest;
import com.onlinebooking.app.service.ICountryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@CrossOrigin
@RequestMapping("api/country")
@Tag(name = "CountryController", description = "CountryController Api")
public class CountryController {

	@Autowired
	private ICountryService countryService;

	// Register country info
	@PostMapping(path = "/register")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@Operation(summary = "Register Country", description = "Register Country details")
	public ResponseEntity<CountryDto> registerCountry(@RequestBody CountryRegistrationRequest countryForm) {
		CountryDto countryDto = new CountryDto();
		countryDto.setCountryCode(countryForm.getCountryCode());
		countryDto.setCountryName(countryForm.getCountryName());
		countryDto = countryService.registerCountry(countryDto);
		return new ResponseEntity<CountryDto>(countryDto, HttpStatus.OK);
	}

	// Find country info by id
	@GetMapping(value = "/findById")
	@ResponseBody
	@PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
	@Operation(summary = "Find By Country", description = "Find By Country details")
	public CountryDto findById(@RequestParam(name = "countryId") Integer countryId) {
		return countryService.findCountryById(countryId);
	}

	@PutMapping(path = "/update")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@Operation(summary = "Update Country", description = "Update Country details")
	public ResponseEntity<CountryDto> updateCountry(@Valid @RequestBody CountryUpdateRequest countryUpdateForm) {
		CountryDto countryDto = new CountryDto();
		countryDto.setCountryId(countryUpdateForm.getCountryId());
		countryDto.setCountryCode(countryUpdateForm.getCountryCode());
		countryDto.setCountryName(countryUpdateForm.getCountryName());
		countryDto = countryService.updateCountry(countryDto);
		return new ResponseEntity<CountryDto>(countryDto, HttpStatus.OK);
	}

	@DeleteMapping(path = "/delete")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@Operation(summary = "Delete Country", description = "Delete Country details")
	public ResponseEntity<String> deleteCountry(@RequestParam(name = "countryId") Integer countryId) {
		int result = countryService.deleteCountry(countryId);
		if (result != 0) {
			String body = "Delete Successful";
			return new ResponseEntity<String>(body, HttpStatus.OK);
		}
		String body = "Delete failed";
		return new ResponseEntity<String>(body, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	// Find All Countries info
	@GetMapping(path = "/getAllCountries")
	@PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
	@ResponseBody
	@Operation(summary = "Get All Countries", description = "Get All Countries details")
	public List<CountryDto> getAllCountries() {
		List<CountryDto> countryDtoList = countryService.getAllCountries();
		return countryDtoList;
	}

}
