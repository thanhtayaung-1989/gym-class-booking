package com.onlinebooking.app.entity;

import com.onlinebooking.app.enums.RolesEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "roles")
public class Roles {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "rolesid", length = 10)
	private int rolesId;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "rolesname", length = 50)
	private RolesEnum rolesname;

	public int getRolesId() {
		return rolesId;
	}

	public void setRolesId(int rolesId) {
		this.rolesId = rolesId;
	}

	public RolesEnum getRolesname() {
		return rolesname;
	}

	public void setRolesname(RolesEnum rolesname) {
		this.rolesname = rolesname;
	}



}
