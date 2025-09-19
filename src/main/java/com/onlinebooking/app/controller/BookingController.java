package com.onlinebooking.app.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
import com.onlinebooking.app.dto.BookingDto;
import com.onlinebooking.app.dto.GymPackageDto;
import com.onlinebooking.app.dto.UserDto;
import com.onlinebooking.app.request.BookingRegistrationRequest;
import com.onlinebooking.app.request.BookingUpdateRequest;
import com.onlinebooking.app.response.BookingResponse;
import com.onlinebooking.app.service.IBookingService;
import com.onlinebooking.app.service.IGymPackageService;
import com.onlinebooking.app.service.IUserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@CrossOrigin
@RequestMapping("api/booking")
@Tag(name = "BookingController", description = "BookingController Api")
public class BookingController {

	@Autowired
	private IBookingService bookingService;

	@Autowired
	private IGymPackageService gymPackageService;

	@Autowired
	private IUserService userSerivce;

	// Register booking info
	@PostMapping(path = "/register")
	@PreAuthorize("hasRole('ROLE_USER')")
	@Operation(summary = "Register Booking", description = "Register Booking details")
	public ResponseEntity<String> registerBooking(@RequestBody BookingRegistrationRequest request) {

		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		UserDto userDto = userSerivce.findByName(userName);

		BookingDto bookingDto = new BookingDto();

		if (userDto == null) {
			return new ResponseEntity<String>("User not found.", HttpStatus.INTERNAL_SERVER_ERROR);
		}

		List<Integer> packageIds = gymPackageService.findPackagesByCountryCode(userDto.getCountryDto().getCountryCode())
				.stream().map(GymPackageDto::getPackageId).collect(Collectors.toList());

		if (!packageIds.contains(request.getPackageId())) {
			return new ResponseEntity<String>("This package is not available in your country.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}

		GymPackageDto gymPackageDto = gymPackageService.findByGymPackageId(request.getPackageId());

		if (gymPackageDto == null) {
			return new ResponseEntity<String>("Gym Package not found.", HttpStatus.INTERNAL_SERVER_ERROR);
		}

		bookingDto.setGymPackageDto(gymPackageDto);
		bookingDto.setUserDto(userDto);

		bookingDto = bookingService.registerBooking(bookingDto);

		return new ResponseEntity<String>(String.valueOf(bookingDto.getBookingId()), HttpStatus.OK);
	}

	// Find booking info by id
	@GetMapping(value = "/findByBookingId")
	@ResponseBody
	@PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
	@Operation(summary = "Find By Booking Id", description = "Find By Booking Id details")
	public ResponseEntity<BookingResponse> findByBookingId(@RequestParam(name = "bookindId") Integer bookindId) {

		BookingDto bookingDto = bookingService.findByBookingId(bookindId);

		BookingResponse response = new BookingResponse();
		response.setBookindId(bookingDto.getBookingId());
		response.setCountryCode(bookingDto.getUserDto().getCountryDto().getCountryCode());
		response.setPackageName(bookingDto.getGymPackageDto().getPackageName());
		response.setUserName(bookingDto.getUserDto().getUserName());

		return new ResponseEntity<BookingResponse>(response, HttpStatus.OK);
	}

	@PutMapping(path = "/update")
	@PreAuthorize("hasRole('ROLE_USER')")
	@Operation(summary = "Update Booking", description = "Update Booking details")
	public ResponseEntity<String> updateBooking(@RequestBody BookingUpdateRequest request) {
		BookingDto bookingDto = new BookingDto();

		bookingDto.setBookingId(request.getBookingId());

		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		UserDto userDto = userSerivce.findByName(userName);

		if (userDto == null) {
			return new ResponseEntity<String>("User not found.", HttpStatus.INTERNAL_SERVER_ERROR);
		}

		List<Integer> packageIds = gymPackageService.findPackagesByCountryCode(userDto.getCountryDto().getCountryCode())
				.stream().map(GymPackageDto::getPackageId).collect(Collectors.toList());

		if (!packageIds.contains(request.getPackageId())) {
			return new ResponseEntity<String>("This package is not available in your country.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}

		GymPackageDto gymPackageDto = gymPackageService.findByGymPackageId(request.getPackageId());

		if (gymPackageDto == null) {
			return new ResponseEntity<String>("Gym Package not found.", HttpStatus.INTERNAL_SERVER_ERROR);
		}

		bookingDto.setGymPackageDto(gymPackageDto);
		bookingDto.setUserDto(userDto);

		bookingDto = bookingService.registerBooking(bookingDto);

		return new ResponseEntity<String>(String.valueOf(bookingDto.getBookingId()), HttpStatus.OK);
	}

	@DeleteMapping(path = "/cancel")
	@PreAuthorize("hasRole('ROLE_USER')")
	@Operation(summary = "Cancel Booking", description = "Cancel Booking details")
	public ResponseEntity<String> cancelBookings(@RequestParam(name = "bookingId") Integer bookingId) {
		BookingDto bookingDto = bookingService.findByBookingId(bookingId);

		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		UserDto userDto = userSerivce.findByName(userName);

		if (userDto == null) {
			return new ResponseEntity<String>("User not found.", HttpStatus.INTERNAL_SERVER_ERROR);
		}

		List<Integer> packageIds = gymPackageService.findPackagesByCountryCode(userDto.getCountryDto().getCountryCode())
				.stream().map(GymPackageDto::getPackageId).collect(Collectors.toList());

		if (!packageIds.contains(bookingDto.getGymPackageDto().getPackageId())) {
			return new ResponseEntity<String>("This package is not available in your country.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}

		int result = bookingService.cancelBookings(bookingId);
		if (result != 0) {
			String body = "Delete Successful";
			return new ResponseEntity<String>(body, HttpStatus.OK);
		}
		String body = "Delete failed";
		return new ResponseEntity<String>(body, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	// Find All Booking info
	@GetMapping(path = "/getAllBooking")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@ResponseBody
	@Operation(summary = "Get All Booking", description = "Get All Booking details")
	public List<BookingResponse> getAllBooking() {

		List<BookingDto> bookingDtoList = bookingService.getAllBooking();

		return bookingDtoList.stream().map(bookingDto -> {
			BookingResponse response = new BookingResponse();
			response.setBookindId(bookingDto.getBookingId());
			response.setCountryCode(bookingDto.getUserDto().getCountryDto().getCountryCode());
			response.setPackageName(bookingDto.getGymPackageDto().getPackageName());
			response.setUserName(bookingDto.getUserDto().getUserName());

			return response;

		}).collect(Collectors.toList());

	}

	@PutMapping(path = "/payment")
	@PreAuthorize("hasRole('ROLE_USER')")
	public ResponseEntity<String> payment(@RequestParam(name = "bookingId") Integer bookingId) {

		BookingDto bookingDto = bookingService.findByBookingId(bookingId);

		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		UserDto userDto = userSerivce.findByName(userName);

		if (userDto == null) {
			return new ResponseEntity<String>("User not found.", HttpStatus.INTERNAL_SERVER_ERROR);
		}

		List<Integer> packageIds = gymPackageService.findPackagesByCountryCode(userDto.getCountryDto().getCountryCode())
				.stream().map(GymPackageDto::getPackageId).collect(Collectors.toList());

		if (!packageIds.contains(bookingDto.getGymPackageDto().getPackageId())) {
			return new ResponseEntity<String>("This package is not available in your country.", HttpStatus.INTERNAL_SERVER_ERROR);
		}

		bookingService.payment(bookingId);

		boolean isPaid = bookingService.findPaymentStatusById(bookingId);

		if (!isPaid) {
			return new ResponseEntity<String>("Payment Error.", HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return new ResponseEntity<String>("Payment Successful", HttpStatus.OK);
	}

}
