package com.onlinebooking.app.repo;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.onlinebooking.app.entity.GymPackage;

@Repository
public interface IGymPackageRepository extends JpaRepository<GymPackage, Integer> {
	
	@Query("SELECT g FROM GymPackage g WHERE g.country.countryCode = :countryCode")
    List<GymPackage> findByCountryCode(@Param("countryCode") String countryCode);
	
	@Query("SELECT g.bookingCount FROM GymPackage g WHERE g.packageId = :packageId")
	Integer findBookingCountById(@Param("packageId") Integer packageId);
	
}
