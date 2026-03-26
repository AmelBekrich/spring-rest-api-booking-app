package com.booking.booking_system.repository;

import com.booking.booking_system.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {
    List<Booking> findByRoomIdAndCheckOutTimeAfterAndCheckInTimeBefore(int roomId, LocalDateTime checkIn, LocalDateTime checkOut);
}
