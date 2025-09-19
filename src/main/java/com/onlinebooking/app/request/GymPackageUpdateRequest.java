package com.onlinebooking.app.request;

import java.time.LocalDate;
import java.time.LocalTime;

public class GymPackageUpdateRequest {
	
	private int packageId;

	private String packageName;

	private String description;

	private double durationMonths;

	private LocalDate startDate;

	private LocalDate endDate;

	private TimeDTO startTime;

	private TimeDTO endTime;
	
	private double fees;

	private String countryCode;

	public int getPackageId() {
		return packageId;
	}

	public void setPackageId(int packageId) {
		this.packageId = packageId;
	}
	
	public String getPackageName() {
		return packageName;
	}

	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getDurationMonths() {
		return durationMonths;
	}

	public void setDurationMonths(double durationMonths) {
		this.durationMonths = durationMonths;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public TimeDTO getStartTime() {
		return startTime;
	}

	public void setStartTime(TimeDTO startTime) {
		this.startTime = startTime;
	}

	public TimeDTO getEndTime() {
		return endTime;
	}

	public void setEndTime(TimeDTO endTime) {
		this.endTime = endTime;
	}
	
	public double getFees() {
		return fees;
	}

	public void setFees(double fees) {
		this.fees = fees;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}
	

	public static class TimeDTO {
        private int hour;
        private int minute;
        private int second;

        public LocalTime toLocalTime() {
            return LocalTime.of(hour, minute, second);
        }

		public int getHour() {
			return hour;
		}

		public void setHour(int hour) {
			this.hour = hour;
		}

		public int getMinute() {
			return minute;
		}

		public void setMinute(int minute) {
			this.minute = minute;
		}

		public int getSecond() {
			return second;
		}

		public void setSecond(int second) {
			this.second = second;
		}

       
    }

}
