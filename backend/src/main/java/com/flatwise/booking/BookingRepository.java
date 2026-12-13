package com.flatwise.booking;
import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.time.LocalDate; import java.util.Optional;
public interface BookingRepository extends JpaRepository<Booking,Long>{ Optional<Booking> findByReference(String reference); @Query("select count(b) from Booking b where b.property.id=:pid and b.bookingStatus='CONFIRMED' and b.checkIn < :out and b.checkOut > :in") long conflicts(@Param("pid") Long pid,@Param("in") LocalDate in,@Param("out") LocalDate out); }
