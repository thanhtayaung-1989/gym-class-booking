package com.onlinebooking.app.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.onlinebooking.app.entity.Booking;


@Repository
public interface IBookingRepository extends JpaRepository<Booking, Integer> {
	
	@Modifying
	@Query("UPDATE Booking b SET b.isPaid = true WHERE b.bookingId = :bookingId")
    int payment(@Param("bookingId") Integer bookingId);
	
	@Query("SELECT b.isPaid FROM Booking b WHERE b.bookingId = :bookingId")
	Boolean findPaymentStatusById(@Param("bookingId") Integer bookingId);

}
