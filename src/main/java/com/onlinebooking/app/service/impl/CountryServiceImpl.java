package com.onlinebooking.app.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.onlinebooking.app.dto.CountryDto;
import com.onlinebooking.app.entity.Country;
import com.onlinebooking.app.repo.ICountryRepository;
import com.onlinebooking.app.service.ICountryService;

@Service
@Transactional
public class CountryServiceImpl implements ICountryService {

	@Autowired
	private ICountryRepository countryRepository;

	// Set Country Entity list to Country Dto list.
	private List<CountryDto> getCountryDtoList(List<Country> countryList) {
		return countryList.stream().map(country -> {
			CountryDto countryDto = new CountryDto();

			countryDto.setCountryId(country.getCountryId());
			countryDto.setCountryCode(country.getCountryCode());
			countryDto.setCountryName(country.getCountryName());

			return countryDto;
		}).collect(Collectors.toList());
	}

	@Override
	public CountryDto registerCountry(CountryDto countryDto) {
		Country country = new Country();

		country.setCountryCode(countryDto.getCountryCode());
		country.setCountryName(countryDto.getCountryName());

		// Register country info
		int countryId = countryRepository.save(country).getCountryId();
		countryDto.setCountryId(countryId);

		return countryDto;
	}

	@Override
	public CountryDto findCountryById(int countryId) {
		Optional<Country> country = countryRepository.findById(countryId);

		if (!country.isEmpty()) {
			CountryDto countryDto = new CountryDto();
			countryDto.setCountryId(country.get().getCountryId());
			countryDto.setCountryCode(country.get().getCountryCode());
			countryDto.setCountryName(country.get().getCountryName());
			return countryDto;
		}
		return null;
	}

	@Override
	public CountryDto updateCountry(CountryDto countryDto) {
		if (countryRepository.existsById(countryDto.getCountryId())) {
			Country country = new Country();
			country.setCountryId(countryDto.getCountryId());
			country.setCountryCode(countryDto.getCountryCode());
			country.setCountryName(countryDto.getCountryName());

			countryRepository.save(country);
			return countryDto;
		}
		return null;
	}

	@Override
	public int deleteCountry(int countryId) {
		if (countryRepository.existsById(countryId)) {
			countryRepository.deleteById(countryId);
			return 1;
		}
		return 0;
	}

	@Override
	public List<CountryDto> getAllCountries() {
		List<Country> countryList = countryRepository.findAll();
		if (!countryList.isEmpty()) {
			return getCountryDtoList(countryList);
		}
		return null;
	}

	@Override
	public CountryDto findCountryByCode(String countryCode) {
		Optional<Country> countryOptional = countryRepository.findByCountryCode(countryCode);
		if (countryOptional.isPresent()) {
			CountryDto dto = new CountryDto();
			dto.setCountryId(countryOptional.get().getCountryId());
			dto.setCountryCode(countryOptional.get().getCountryCode());
			dto.setCountryName(countryOptional.get().getCountryName());
			return dto;
		}
		return null;
	}

}
