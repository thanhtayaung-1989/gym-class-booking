package com.onlinebooking.app.response;

public class BookingResponse {
	
	private int bookindId;
	
	private String userName;
	
	private String countryCode;
	
	private String packageName;

	public int getBookindId() {
		return bookindId;
	}

	public void setBookindId(int bookindId) {
		this.bookindId = bookindId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getPackageName() {
		return packageName;
	}

	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}

}
