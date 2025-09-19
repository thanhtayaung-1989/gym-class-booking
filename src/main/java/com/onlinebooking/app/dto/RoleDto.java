package com.onlinebooking.app.dto;

import com.onlinebooking.app.enums.RolesEnum;

public class RoleDto {

	private int rolesId;
	
	private RolesEnum rolesName;
	
	public int getRolesId() {
		return rolesId;
	}

	public void setRolesId(int rolesId) {
		this.rolesId = rolesId;
	}

	public RolesEnum getRolesName() {
		return rolesName;
	}

	public void setRolesName(RolesEnum rolesName) {
		this.rolesName = rolesName;
	}

}
