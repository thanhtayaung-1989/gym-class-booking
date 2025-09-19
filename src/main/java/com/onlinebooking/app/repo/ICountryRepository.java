package com.onlinebooking.app.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.onlinebooking.app.entity.Country;

@Repository
public interface ICountryRepository extends JpaRepository<Country, Integer> {
	
	Optional<Country> findByCountryCode(String countryCode);

}
