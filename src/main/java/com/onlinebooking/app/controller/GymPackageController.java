package com.onlinebooking.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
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
import com.onlinebooking.app.dto.GymPackageDto;
import com.onlinebooking.app.dto.UserDto;
import com.onlinebooking.app.entity.GymPackage;
import com.onlinebooking.app.request.CountryRegistrationRequest;
import com.onlinebooking.app.request.CountryUpdateRequest;
import com.onlinebooking.app.request.GymPackageRegisterRequest;
import com.onlinebooking.app.request.GymPackageUpdateRequest;
import com.onlinebooking.app.service.ICountryService;
import com.onlinebooking.app.service.IGymPackageService;
import com.onlinebooking.app.service.IUserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@CrossOrigin
@RequestMapping("api/gympackage")
@Tag(name = "GymPackageController", description = "GymPackageController Api")
public class GymPackageController {

	@Autowired
	private IGymPackageService gymPackageService;
	
	@Autowired
	private ICountryService countryService;
	
	@Autowired
	private IUserService userSerivce;

	// Register gym package info
	@PostMapping(path = "/register")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@Operation(summary = "Register Gym Package", description = "Register Gym Package details")
	public ResponseEntity<String> registerGymPackage(@RequestBody GymPackageRegisterRequest request) {
		GymPackageDto gymPackageDto = new GymPackageDto();

		gymPackageDto.setPackageName(request.getPackageName());
		gymPackageDto.setDescription(request.getDescription());
		gymPackageDto.setDurationMonths(request.getDurationMonths());
		gymPackageDto.setStartDate(request.getStartDate());
		gymPackageDto.setStartTime(request.getStartTime().toLocalTime());
		gymPackageDto.setEndDate(request.getEndDate());
		gymPackageDto.setEndTime(request.getEndTime().toLocalTime());
		gymPackageDto.setFees(request.getFees());
		
		CountryDto countryDto = countryService.findCountryByCode(request.getCountryCode());
		
		if(countryDto != null) {
			gymPackageDto.setCountryDto(countryDto);
		} else {
			return new ResponseEntity<String>("Country not found", HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		gymPackageDto = gymPackageService.registerGymPackages(gymPackageDto);
		
		return new ResponseEntity<String>(String.valueOf(gymPackageDto.getPackageId()), HttpStatus.OK);
	}

	// Find gym package info by id
	@GetMapping(value = "/findPackagesByCountryCode")
	@ResponseBody
	@PreAuthorize("hasRole('ROLE_USER')")
	@Operation(summary = "Find Package", description = "Find Package By Country Code")
	public ResponseEntity<List<GymPackageDto>> findPackagesByCountryCode() {
		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		UserDto userDto = userSerivce.findByName(userName);
        
		List<GymPackageDto> gymPackageDtoList  = gymPackageService.findPackagesByCountryCode(userDto.getCountryDto().getCountryCode());
		
		return new ResponseEntity<List<GymPackageDto>>(gymPackageDtoList, HttpStatus.OK);
	}

	@PutMapping(path = "/update")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@Operation(summary = "Update Gym Package", description = "Update Gym Package Details")
	public ResponseEntity<String> updateGymPackages(@RequestBody GymPackageUpdateRequest request) {
		GymPackageDto gymPackageDto = new GymPackageDto();

		gymPackageDto.setPackageId(request.getPackageId());
		gymPackageDto.setPackageName(request.getPackageName());
		gymPackageDto.setDescription(request.getDescription());
		gymPackageDto.setDurationMonths(request.getDurationMonths());
		gymPackageDto.setStartDate(request.getStartDate());
		gymPackageDto.setStartTime(request.getStartTime().toLocalTime());
		gymPackageDto.setEndDate(request.getEndDate());
		gymPackageDto.setEndTime(request.getEndTime().toLocalTime());
		gymPackageDto.setFees(request.getFees());
		
		CountryDto countryDto = countryService.findCountryByCode(request.getCountryCode());
		
		if(countryDto != null) {
			gymPackageDto.setCountryDto(countryDto);
		}
		
		gymPackageDto = gymPackageService.updateGymPackages(gymPackageDto);
		
		return new ResponseEntity<String>(String.valueOf(gymPackageDto.getPackageId()), HttpStatus.OK);
	}

	@DeleteMapping(path = "/delete")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@Operation(summary = "Delete Gym Package", description = "Delete Gym Package Details")
	public ResponseEntity<String> deleteGymPackages(@RequestParam(name = "gymPackageId") Integer gymPackageId) {
		int result = gymPackageService.deleteGymPackages(gymPackageId);
		if (result != 0) {
			String body = "Delete Successful";
			return new ResponseEntity<String>(body, HttpStatus.OK);
		}
		String body = "Delete failed";
		return new ResponseEntity<String>(body, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	// Find All Gym Packages info
	@GetMapping(path = "/getAllGymPackages")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@ResponseBody
	@Operation(summary = "Get All Gym Package", description = "Get All Gym Package Details")
	public List<GymPackageDto> getAllGymPackages() {
		List<GymPackageDto> gymPackageDtoList = gymPackageService.getAllGymPackages();
		return gymPackageDtoList;
	}

}
