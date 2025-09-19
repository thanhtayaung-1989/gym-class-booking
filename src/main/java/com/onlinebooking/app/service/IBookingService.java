package com.onlinebooking.app.service;

import java.util.List;
import com.onlinebooking.app.dto.BookingDto;


public interface IBookingService {

	// Register booking info
	public BookingDto registerBooking(BookingDto bookingDto);
	
	// Find booking dto by package id
	public BookingDto findByBookingId(int bookingId);

	// Update booking info
	public BookingDto updateBooking(BookingDto bookingDto);

	// Cancel booking info
	public int cancelBookings(int bookingId);

	// Get all booking info
	public List<BookingDto> getAllBooking();
	
	// Payment for booking info
	public void payment(int bookingId);
	
	// Find Payment Status by booking id
	Boolean findPaymentStatusById(int bookingId);
	
}
