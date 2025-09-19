package com.onlinebooking.app.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.onlinebooking.app.dto.CountryDto;
import com.onlinebooking.app.dto.GymPackageDto;
import com.onlinebooking.app.entity.Country;
import com.onlinebooking.app.entity.GymPackage;
import com.onlinebooking.app.repo.ICountryRepository;
import com.onlinebooking.app.repo.IGymPackageRepository;
import com.onlinebooking.app.service.ICountryService;
import com.onlinebooking.app.service.IGymPackageService;

@Service
@Transactional
public class GymPackageServiceImpl implements IGymPackageService {

	@Autowired
	private IGymPackageRepository gymPackageRepository;

	// Set Country Entity list to Country Dto list.
	private List<GymPackageDto> getGymPackageDtoList(List<GymPackage> gymPackageList) {
		return gymPackageList.stream().map(gymPackage -> {
			GymPackageDto gymPackageDto = new GymPackageDto();

			gymPackageDto.setPackageId(gymPackage.getPackageId());
			gymPackageDto.setPackageName(gymPackage.getPackageName());
			gymPackageDto.setDescription(gymPackage.getDescription());
			gymPackageDto.setDurationMonths(gymPackage.getDurationMonths());
			gymPackageDto.setStartDate(gymPackage.getStartDate());
			gymPackageDto.setStartTime(gymPackage.getStartTime());
			gymPackageDto.setEndDate(gymPackage.getEndDate());
			gymPackageDto.setEndTime(gymPackage.getEndTime());
			gymPackageDto.setFees(gymPackage.getFees());
			gymPackageDto.setBookingCount(gymPackage.getBookingCount());
			gymPackageDto.setPaymentCount(gymPackage.getPaymentCount());
			
			if (gymPackage.getCountry() != null) {
				CountryDto countryDto = new CountryDto();
				countryDto.setCountryId(gymPackage.getCountry().getCountryId());
				countryDto.setCountryCode(gymPackage.getCountry().getCountryCode());
				countryDto.setCountryName(gymPackage.getCountry().getCountryName());
				
				gymPackageDto.setCountryDto(countryDto);
			}

			return gymPackageDto;
		}).collect(Collectors.toList());
	}

	@Override
	public GymPackageDto registerGymPackages(GymPackageDto gymPackageDto) {
		GymPackage gymPackage = new GymPackage();

		gymPackage.setPackageName(gymPackageDto.getPackageName());
		gymPackage.setDescription(gymPackageDto.getDescription());
		gymPackage.setDurationMonths(gymPackageDto.getDurationMonths());
		gymPackage.setStartDate(gymPackageDto.getStartDate());
		gymPackage.setStartTime(gymPackageDto.getStartTime());
		gymPackage.setEndDate(gymPackageDto.getEndDate());
		gymPackage.setEndTime(gymPackageDto.getEndTime());
		gymPackage.setFees(gymPackage.getFees());
		
		if(gymPackageDto.getCountryDto() != null) {
			Country country = new Country();
			
			country.setCountryId(gymPackageDto.getCountryDto().getCountryId());
			country.setCountryCode(gymPackageDto.getCountryDto().getCountryCode());
			country.setCountryName(gymPackageDto.getCountryDto().getCountryName());
			
			gymPackage.setCountry(country);
		}
		

		// Register country info
		int gymPackageId = gymPackageRepository.save(gymPackage).getPackageId();
		gymPackageDto.setPackageId(gymPackageId);

		return gymPackageDto;
	}

	@Override
	public GymPackageDto findByGymPackageId(int gymPackageId) {
		Optional<GymPackage> gymPackageOptional = gymPackageRepository.findById(gymPackageId);
		if(gymPackageOptional.isPresent()) {
			GymPackageDto gymPackageDto = new GymPackageDto();
			GymPackage gymPackage = gymPackageOptional.get();

			gymPackageDto.setPackageId(gymPackage.getPackageId());
			gymPackageDto.setPackageName(gymPackage.getPackageName());
			gymPackageDto.setDescription(gymPackage.getDescription());
			gymPackageDto.setDurationMonths(gymPackage.getDurationMonths());
			gymPackageDto.setStartDate(gymPackage.getStartDate());
			gymPackageDto.setStartTime(gymPackage.getStartTime());
			gymPackageDto.setEndDate(gymPackage.getEndDate());
			gymPackageDto.setEndTime(gymPackage.getEndTime());
			gymPackageDto.setFees(gymPackage.getFees());
			gymPackageDto.setBookingCount(gymPackage.getBookingCount());
			gymPackageDto.setPaymentCount(gymPackage.getPaymentCount());
			
			if (gymPackage.getCountry() != null) {
				CountryDto countryDto = new CountryDto();
				countryDto.setCountryId(gymPackage.getCountry().getCountryId());
				countryDto.setCountryCode(gymPackage.getCountry().getCountryCode());
				countryDto.setCountryName(gymPackage.getCountry().getCountryName());
				
				gymPackageDto.setCountryDto(countryDto);
				
			}
			
			return gymPackageDto;
		}
		return null;
	}

	 
	@Override
	public List<GymPackageDto> findPackagesByCountryCode(String countryCode) {
		List<GymPackage> gymPackageList = gymPackageRepository.findByCountryCode(countryCode);
		
		return getGymPackageDtoList(gymPackageList);
	}

	@Override
	public GymPackageDto updateGymPackages(GymPackageDto gymPackageDto) {
		if (gymPackageRepository.existsById(gymPackageDto.getPackageId())) {
			GymPackage gymPackage = new GymPackage();			
			
			gymPackage.setPackageId(gymPackageDto.getPackageId());
			gymPackage.setPackageName(gymPackageDto.getPackageName());
			gymPackage.setDescription(gymPackageDto.getDescription());
			gymPackage.setDurationMonths(gymPackageDto.getDurationMonths());
			gymPackage.setStartDate(gymPackageDto.getStartDate());
			gymPackage.setStartTime(gymPackageDto.getStartTime());
			gymPackage.setEndDate(gymPackageDto.getEndDate());
			gymPackage.setEndTime(gymPackageDto.getEndTime());
			gymPackage.setFees(gymPackageDto.getFees());
			
			if(gymPackageDto.getCountryDto() != null) {
				Country country = new Country();
				country.setCountryId(gymPackageDto.getCountryDto().getCountryId());
				country.setCountryCode(gymPackageDto.getCountryDto().getCountryCode());
				country.setCountryName(gymPackageDto.getCountryDto().getCountryName());
				
				gymPackage.setCountry(country);
			}			

			gymPackageRepository.save(gymPackage);
			
			return gymPackageDto;
		}
		return null;
	}

	@Override
	public int deleteGymPackages(int gymPackageId) {
		if (gymPackageRepository.existsById(gymPackageId)) {
			gymPackageRepository.deleteById(gymPackageId);
			return 1;
		}
		return 0;
	}

	@Override
	public List<GymPackageDto> getAllGymPackages() {
		List<GymPackage> gymPackageList = gymPackageRepository.findAll();
		if (!gymPackageList.isEmpty()) {
			return getGymPackageDtoList(gymPackageList);
		}
		return null;
	}

}
