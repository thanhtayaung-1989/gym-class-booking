package com.onlinebooking.app.service;

import com.onlinebooking.app.dto.UserDto;

public interface IUserService {

	public int saveUser(UserDto userDto);
	
	public int changePassword(UserDto userDto);
	
	public UserDto findByName(String userName);

}
