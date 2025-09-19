package com.onlinebooking.app.request;


public class BookingUpdateRequest {
	
	private int bookingId;
	
	private int packageId;
	
	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public int getPackageId() {
		return packageId;
	}

	public void setPackageId(int packageId) {
		this.packageId = packageId;
	}

}
