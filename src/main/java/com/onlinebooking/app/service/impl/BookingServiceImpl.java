package com.onlinebooking.app.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.onlinebooking.app.dto.BookingDto;
import com.onlinebooking.app.dto.CountryDto;
import com.onlinebooking.app.dto.GymPackageDto;
import com.onlinebooking.app.dto.UserDto;
import com.onlinebooking.app.entity.Booking;
import com.onlinebooking.app.entity.Country;
import com.onlinebooking.app.entity.GymPackage;
import com.onlinebooking.app.entity.Users;
import com.onlinebooking.app.repo.IBookingRepository;
import com.onlinebooking.app.repo.IGymPackageRepository;
import com.onlinebooking.app.service.IBookingService;

@Service
@Transactional
public class BookingServiceImpl implements IBookingService {
	
	@Autowired
	private IBookingRepository bookingRepository;
	
	@Autowired
	private IGymPackageRepository gymPackageRepository;

	// Set Booking Entity list to Booking Dto list.
	private List<BookingDto> getBookingDtoList(List<Booking> bookingList) {
		return bookingList.stream().map(booking -> {
			BookingDto bookingDto = new BookingDto();
			
			bookingDto.setBookingId(booking.getBookingId());
			
			GymPackage gymPackage = booking.getGymPackage();
			GymPackageDto gymPackageDto = new GymPackageDto();
			CountryDto countryDto = new CountryDto();
			UserDto userDto = new UserDto();
			
			gymPackageDto.setDescription(gymPackage.getDescription());
			gymPackageDto.setDurationMonths(gymPackage.getDurationMonths());
			gymPackageDto.setEndDate(gymPackage.getEndDate());
			gymPackageDto.setEndTime(gymPackage.getEndTime());
			gymPackageDto.setPackageId(gymPackage.getPackageId());
			gymPackageDto.setPackageName(gymPackage.getPackageName());
			gymPackageDto.setStartDate(gymPackage.getStartDate());
			gymPackageDto.setStartTime(gymPackage.getStartTime());
			gymPackageDto.setFees(gymPackage.getFees());
			
			Country country = gymPackage.getCountry();
			
			countryDto.setCountryCode(country.getCountryCode());
			countryDto.setCountryId(country.getCountryId());
			countryDto.setCountryName(country.getCountryName());
			
			gymPackageDto.setCountryDto(countryDto);
			
			Users user = booking.getUser();
			
			userDto.setUserId(user.getUserId());
			userDto.setUserName(user.getUsername());
			userDto.setRoles(user.getRoles());
			userDto.setPhoneNo(user.getPhoneno());
			userDto.setPassword(user.getPassword());
			userDto.setFullName(user.getFullname());
			userDto.setEmail(user.getEmail());
			userDto.setDateOfBirth(user.getDateofbirth());
			userDto.setCountryDto(countryDto);
			
			bookingDto.setUserDto(userDto);			
			
			bookingDto.setGymPackageDto(gymPackageDto);
		

			return bookingDto;
		}).collect(Collectors.toList());
	}	
	
	@Override
	public BookingDto registerBooking(BookingDto bookingDto) {
		Booking booking = new Booking();
		Users user = new Users();
		GymPackage gymPackage = new GymPackage();
		Country country = new Country();
		
		if(bookingDto.getUserDto() != null) {
			user.setUserId(bookingDto.getUserDto().getUserId());
			user.setUsername(bookingDto.getUserDto().getUserName());
			user.setRoles(bookingDto.getUserDto().getRoles());
			user.setPhoneno(bookingDto.getUserDto().getPhoneNo());
			user.setPassword(bookingDto.getUserDto().getPassword());
			user.setFullname(bookingDto.getUserDto().getFullName());
			user.setEmail(bookingDto.getUserDto().getEmail());
			user.setDateofbirth(bookingDto.getUserDto().getDateOfBirth());
			
			if(bookingDto.getUserDto().getCountryDto() != null) {
				country.setCountryCode(bookingDto.getUserDto().getCountryDto().getCountryCode());
				country.setCountryId(bookingDto.getUserDto().getCountryDto().getCountryId());
				country.setCountryName(bookingDto.getUserDto().getCountryDto().getCountryName());
				user.setCountry(country);
			}
			
			booking.setUser(user);
		}
		
		if(bookingDto.getGymPackageDto() != null) {
			gymPackage.setCountry(country);
			gymPackage.setDescription(bookingDto.getGymPackageDto().getDescription());
			gymPackage.setDurationMonths(bookingDto.getGymPackageDto().getDurationMonths());
			gymPackage.setEndDate(bookingDto.getGymPackageDto().getEndDate());
			gymPackage.setEndTime(bookingDto.getGymPackageDto().getEndTime());
			gymPackage.setPackageId(bookingDto.getGymPackageDto().getPackageId());
			gymPackage.setPackageName(bookingDto.getGymPackageDto().getPackageName());
			gymPackage.setStartDate(bookingDto.getGymPackageDto().getStartDate());
			gymPackage.setStartTime(bookingDto.getGymPackageDto().getStartTime());
			gymPackage.setFees(bookingDto.getGymPackageDto().getFees());
			
			int bookingCount = gymPackageRepository.findBookingCountById(bookingDto.getGymPackageDto().getPackageId());
			
			gymPackage.setBookingCount(bookingCount + 1);
			
			booking.setGymPackage(gymPackage);
		}
		

		// Register country info
		int bookingId = bookingRepository.save(booking).getBookingId();
		bookingDto.setBookingId(bookingId);

		return bookingDto;
	}

	@Override
	public BookingDto findByBookingId(int bookingId) {
		Optional<Booking> bookingOptional = bookingRepository.findById(bookingId);
		
		BookingDto bookingDto = new BookingDto();
		GymPackageDto gymPackageDto = new GymPackageDto();
		CountryDto countryDto = new CountryDto();
		UserDto userDto = new UserDto();
		
		if(bookingOptional.isPresent()) {
			Booking booking = bookingOptional.get();
			
			bookingDto.setBookingId(booking.getBookingId());
			
			GymPackage gymPackage = booking.getGymPackage();
			
			gymPackageDto.setDescription(gymPackage.getDescription());
			gymPackageDto.setDurationMonths(gymPackage.getDurationMonths());
			gymPackageDto.setEndDate(gymPackage.getEndDate());
			gymPackageDto.setEndTime(gymPackage.getEndTime());
			gymPackageDto.setPackageId(gymPackage.getPackageId());
			gymPackageDto.setPackageName(gymPackage.getPackageName());
			gymPackageDto.setStartDate(gymPackage.getStartDate());
			gymPackageDto.setStartTime(gymPackage.getStartTime());
			gymPackageDto.setFees(gymPackage.getFees());
			
			Country country = gymPackage.getCountry();
			
			countryDto.setCountryCode(country.getCountryCode());
			countryDto.setCountryId(country.getCountryId());
			countryDto.setCountryName(country.getCountryName());
			
			gymPackageDto.setCountryDto(countryDto);
			
			Users user = booking.getUser();
			
			userDto.setUserId(user.getUserId());
			userDto.setUserName(user.getUsername());
			userDto.setRoles(user.getRoles());
			userDto.setPhoneNo(user.getPhoneno());
			userDto.setPassword(user.getPassword());
			userDto.setFullName(user.getFullname());
			userDto.setEmail(user.getEmail());
			userDto.setDateOfBirth(user.getDateofbirth());
			userDto.setCountryDto(countryDto);
			
			bookingDto.setUserDto(userDto);			
			
			bookingDto.setGymPackageDto(gymPackageDto);
			
			return bookingDto;
		}
		return null;
	}

	@Override
	public BookingDto updateBooking(BookingDto bookingDto) {
		Booking booking = new Booking();
		Users user = new Users();
		GymPackage gymPackage = new GymPackage();
		Country country = new Country();
		
		booking.setBookingId(bookingDto.getBookingId());
		
		if(bookingDto.getUserDto() != null) {
			user.setUserId(bookingDto.getUserDto().getUserId());
			user.setUsername(bookingDto.getUserDto().getUserName());
			user.setRoles(bookingDto.getUserDto().getRoles());
			user.setPhoneno(bookingDto.getUserDto().getPhoneNo());
			user.setPassword(bookingDto.getUserDto().getPassword());
			user.setFullname(bookingDto.getUserDto().getFullName());
			user.setEmail(bookingDto.getUserDto().getEmail());
			user.setDateofbirth(bookingDto.getUserDto().getDateOfBirth());
			
			if(bookingDto.getUserDto().getCountryDto() != null) {
				country.setCountryCode(bookingDto.getUserDto().getCountryDto().getCountryCode());
				country.setCountryId(bookingDto.getUserDto().getCountryDto().getCountryId());
				country.setCountryName(bookingDto.getUserDto().getCountryDto().getCountryName());
				user.setCountry(country);
			}
			
			booking.setUser(user);
		}
		
		if(bookingDto.getGymPackageDto() != null) {
			gymPackage.setCountry(country);
			gymPackage.setDescription(bookingDto.getGymPackageDto().getDescription());
			gymPackage.setDurationMonths(bookingDto.getGymPackageDto().getDurationMonths());
			gymPackage.setEndDate(bookingDto.getGymPackageDto().getEndDate());
			gymPackage.setEndTime(bookingDto.getGymPackageDto().getEndTime());
			gymPackage.setPackageId(bookingDto.getGymPackageDto().getPackageId());
			gymPackage.setPackageName(bookingDto.getGymPackageDto().getPackageName());
			gymPackage.setStartDate(bookingDto.getGymPackageDto().getStartDate());
			gymPackage.setStartTime(bookingDto.getGymPackageDto().getStartTime());
			gymPackage.setFees(bookingDto.getGymPackageDto().getFees());
			
			booking.setGymPackage(gymPackage);
		}
		

		// Register country info
		int bookingId = bookingRepository.save(booking).getBookingId();
		bookingDto.setBookingId(bookingId);

		return bookingDto;
	}

	@Override
	public int cancelBookings(int bookingId) {
		if (bookingRepository.existsById(bookingId)) {
			bookingRepository.deleteById(bookingId);
			return 1;
		}
		return 0;
	}

	@Override
	public List<BookingDto> getAllBooking() {
		List<Booking> bookingList = bookingRepository.findAll();
		if (!bookingList.isEmpty()) {
			return getBookingDtoList(bookingList);
		}
		return null;
	}

	@Override
	public void payment(int bookingId) {
		bookingRepository.payment(bookingId);
	}

	@Override
	public Boolean findPaymentStatusById(int bookingId) {
		return bookingRepository.findPaymentStatusById(bookingId);
	}

}
