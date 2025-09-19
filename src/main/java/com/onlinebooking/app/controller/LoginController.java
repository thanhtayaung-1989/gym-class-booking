package com.onlinebooking.app.controller;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.onlinebooking.app.dto.CountryDto;
import com.onlinebooking.app.dto.UserDto;
import com.onlinebooking.app.request.ChangePasswordRequest;
import com.onlinebooking.app.request.LoginRequest;
import com.onlinebooking.app.request.UserRegisterRequest;
import com.onlinebooking.app.response.JwtResponse;
import com.onlinebooking.app.service.ICountryService;
import com.onlinebooking.app.service.IUserService;
import com.onlinebooking.app.service.impl.UserDetailsImpl;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@CrossOrigin
@RequestMapping("api/users")
@Tag(name = "LoginController", description = "LoginController Api")
public class LoginController {

	@Autowired
	private IUserService userService;
	
	@Autowired
	private ICountryService countryService;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private PasswordEncoder encoder;

	@Value("${gym.app.jwtSecret}")
	private String jwtSecret;

	@Value("${gym.app.jwtExpirationMs}")
	private int jwtExpirationMs;

	@PostMapping(path = "/signup")
	@Operation(summary = "Register User", description = "Register User Details")
	public ResponseEntity<String> registerUser(@RequestBody UserRegisterRequest userRegisterRequest) {

		// Create new user's account
		UserDto userDto = new UserDto();
		userDto.setUserName(userRegisterRequest.getUserName());
		userDto.setPassword(encoder.encode(userRegisterRequest.getPassword()));
		userDto.setRole(userRegisterRequest.getRole());
		userDto.setDateOfBirth(userRegisterRequest.getDateOfBirth());
		userDto.setEmail(userRegisterRequest.getEmail());
		userDto.setFullName(userRegisterRequest.getFullName());
		userDto.setPhoneNo(userRegisterRequest.getPhoneNo());
		
		if("user".equals(userRegisterRequest.getRole())) {
			CountryDto dto = countryService.findCountryByCode(userRegisterRequest.getCountryCode());
			if (dto == null) {
				return new ResponseEntity<String>("Country code not found.", HttpStatus.INTERNAL_SERVER_ERROR);

			}
			userDto.setCountryDto(dto);
		}		
		
		try {
			int userId = userService.saveUser(userDto);
			userDto.setUserId(userId);
		} catch(Exception ex) {
			throw new RuntimeException(ex.getMessage());
		} 
	
		return new ResponseEntity<String>(String.valueOf(userDto.getUserId()), HttpStatus.OK);
	}

	@PostMapping(path = "/signin")
	@Operation(summary = "Login User", description = "Login User Details")
	public ResponseEntity<JwtResponse> authenticateUser(@RequestBody LoginRequest loginRequest) {

		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUserName(), loginRequest.getPassword()));

		SecurityContextHolder.getContext().setAuthentication(authentication);
		String jwt = generateJwtToken(authentication);

		UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
		
		List<String> roles = userDetails.getAuthorities().stream()
		        .map(item -> item.getAuthority())
		        .collect(Collectors.toList());
		
		JwtResponse response = new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(), roles);
		
		return new ResponseEntity<JwtResponse>(response, HttpStatus.OK);

	}
	
	@PostMapping(path = "/changepassword")
	@Operation(summary = "Change Password", description = "Change Password Details")
	public ResponseEntity<String> changePassword(@RequestBody ChangePasswordRequest request) {
		
		UserDto userDto = userService.findByName(request.getUserName());
		if(userDto == null) {
			return new ResponseEntity<String>("User not found", HttpStatus.INTERNAL_SERVER_ERROR);
		}

        if (encoder.matches(userDto.getPassword(), request.getNewPassword())) {
        	return new ResponseEntity<String>("Old password and new password are the same", HttpStatus.INTERNAL_SERVER_ERROR);
        }

        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
        	return new ResponseEntity<String>("New password and confirm password do not match", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
        userDto.setPassword(encoder.encode(request.getNewPassword()));

        userService.changePassword(userDto);
        return ResponseEntity.ok("Password updated successfully");
    }
	
	
	@GetMapping("/get_user_country")
	@PreAuthorize("hasRole('ROLE_USER')")
	@Operation(summary = "Get User Country", description = "Get User Country Details")
    public ResponseEntity<CountryDto> getUserCountry() {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        UserDto userDto = userService.findByName(userName);
        
        return ResponseEntity.ok(userDto.getCountryDto());
    }

	public String generateJwtToken(Authentication authentication) {

		UserDetailsImpl userPrincipal = (UserDetailsImpl) authentication.getPrincipal();

		return Jwts.builder().setSubject((userPrincipal.getUsername())).setIssuedAt(new Date())
				.setExpiration(new Date((new Date()).getTime() + jwtExpirationMs))
				.signWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret)), SignatureAlgorithm.HS256).compact();
	}

}
