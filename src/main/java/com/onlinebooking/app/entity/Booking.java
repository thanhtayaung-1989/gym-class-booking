package com.onlinebooking.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "booking")
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "booking_id", length = 10)
	private int bookingId;

	@ManyToOne
	@JoinColumn(name = "userid", referencedColumnName = "userid")
	private Users user;
	
	@ManyToOne
	@JoinColumn(name = "package_id", referencedColumnName = "package_id")
	private GymPackage gymPackage;
	
	@Column(name = "is_paid")
	private boolean isPaid;
	
	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	public GymPackage getGymPackage() {
		return gymPackage;
	}

	public void setGymPackage(GymPackage gymPackage) {
		this.gymPackage = gymPackage;
	}

	public boolean isPaid() {
		return isPaid;
	}

	public void setPaid(boolean isPaid) {
		this.isPaid = isPaid;
	}

}
