package com.onlinebooking.app.dto;


public class BookingDto {
	
	private int bookingId;
	
	private UserDto userDto;
	
	private GymPackageDto gymPackageDto;
	
	private boolean isPaid;

	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public UserDto getUserDto() {
		return userDto;
	}

	public void setUserDto(UserDto userDto) {
		this.userDto = userDto;
	}

	public GymPackageDto getGymPackageDto() {
		return gymPackageDto;
	}

	public void setGymPackageDto(GymPackageDto gymPackageDto) {
		this.gymPackageDto = gymPackageDto;
	}

	public boolean isPaid() {
		return isPaid;
	}

	public void setPaid(boolean isPaid) {
		this.isPaid = isPaid;
	}	

}
