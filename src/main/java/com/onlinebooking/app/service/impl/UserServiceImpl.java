package com.onlinebooking.app.service.impl;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.onlinebooking.app.dto.CountryDto;
import com.onlinebooking.app.dto.UserDto;
import com.onlinebooking.app.entity.Country;
import com.onlinebooking.app.entity.Roles;
import com.onlinebooking.app.entity.Users;
import com.onlinebooking.app.enums.RolesEnum;
import com.onlinebooking.app.repo.IRoleRepository;
import com.onlinebooking.app.repo.IUserRepository;
import com.onlinebooking.app.service.IUserService;

@Service
@Transactional
public class UserServiceImpl implements IUserService {
	
	@Autowired
	private IUserRepository userRepository;
	
	@Autowired
	private IRoleRepository roleRepository;

	@Override
	public int saveUser(UserDto userDto) {
		Users users = new Users();
		users.setUserId(userDto.getUserId());
		users.setUsername(userDto.getUserName());
		users.setPassword(userDto.getPassword());
		users.setEmail(userDto.getEmail());
		users.setPhoneno(userDto.getPhoneNo());
		users.setFullname(userDto.getFullName());
		users.setDateofbirth(userDto.getDateOfBirth());
		
	    Set<Roles> roles = new HashSet<>();

	    if (userDto.getRole() == null) {
	    	Roles userRole = roleRepository.findByRolesname(RolesEnum.ROLE_USER)
	          .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
	      roles.add(userRole);
	    } else {
	    	switch (userDto.getRole()) {
	    	case "admin":
	        	Roles adminRole = roleRepository.findByRolesname(RolesEnum.ROLE_ADMIN)
	              .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
	          roles.add(adminRole);

	          break;
	    	 case "user":
		        	Roles userRole = roleRepository.findByRolesname(RolesEnum.ROLE_USER)
		              .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
		          roles.add(userRole);
		          
		          Country country = new Country();
		          country.setCountryId(userDto.getCountryDto().getCountryId());
		          country.setCountryCode(userDto.getCountryDto().getCountryCode());
		          country.setCountryName(userDto.getCountryDto().getCountryName());
		          
		          users.setCountry(country);
		          
		          break;
		     default :
		    	 throw new RuntimeException("Role must be 'admin' or 'user'");
	    	}
	    }
		
	    users.setRoles(roles);
	    
		
		return userRepository.save(users).getUserId();
	}

	@Override
	public int changePassword(UserDto userDto) {
		Users users = new Users();
		users.setUserId(userDto.getUserId());
		users.setUsername(userDto.getUserName());
		users.setPassword(userDto.getPassword());
		users.setDateofbirth(userDto.getDateOfBirth());
		users.setEmail(userDto.getEmail());
		users.setFullname(userDto.getFullName());
		users.setPhoneno(userDto.getPhoneNo());
		users.setRoles(userDto.getRoles());
		
		return userRepository.save(users).getUserId();
	}

	@Override
	public UserDto findByName(String userName) {
		Optional<Users> users = userRepository.findByUsername(userName);
		
		if(users.isPresent()) {
			UserDto userDto = new UserDto();
			userDto.setUserId(users.get().getUserId());
			userDto.setUserName(users.get().getUsername());
			userDto.setPassword(users.get().getPassword());
			userDto.setDateOfBirth(users.get().getDateofbirth());
			userDto.setEmail(users.get().getEmail());
			userDto.setFullName(users.get().getFullname());
			userDto.setPhoneNo(users.get().getPhoneno());
			userDto.setRoles(users.get().getRoles());
			
			if(users.get().getCountry() != null) {
				CountryDto countryDto = new CountryDto();
				countryDto.setCountryCode(users.get().getCountry().getCountryCode());
				countryDto.setCountryId(users.get().getCountry().getCountryId());
				countryDto.setCountryName(users.get().getCountry().getCountryName());
				
				userDto.setCountryDto(countryDto);
			}
			
			return userDto;
		}
		
		return null;
	}

}
