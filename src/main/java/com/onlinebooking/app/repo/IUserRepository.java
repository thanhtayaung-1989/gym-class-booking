package com.onlinebooking.app.repo;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.onlinebooking.app.entity.Users;

@Repository
public interface IUserRepository extends JpaRepository<Users, Integer> {
	
	Optional<Users> findByUsername(String username);
	
	@Modifying
	@Query(value = "UPDATE USERS SET PASSWORD = :password WHERE USERNAME = :userName", nativeQuery = true)
	int changePassword(@Param("userName") String userName, @Param("password") String password);
	
}
