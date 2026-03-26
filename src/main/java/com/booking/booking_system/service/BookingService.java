package com.booking.booking_system.service;

import com.booking.booking_system.dto.BookingDTO;
import com.booking.booking_system.model.Booking;
import com.booking.booking_system.model.Room;
import com.booking.booking_system.model.User;
import com.booking.booking_system.repository.BookingRepository;
import com.booking.booking_system.repository.RoomRepository;
import com.booking.booking_system.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    public BookingService(UserRepository userRepository, RoomRepository roomRepository, BookingRepository bookingRepository) {
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.bookingRepository = bookingRepository;
    }

    public BookingDTO roomBooking(BookingDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Room room = roomRepository.findById(dto.getRoomId())
                .orElseThrow(() -> new RuntimeException("Room not found"));

        List<Booking> conflicts = bookingRepository.findByRoomIdAndCheckOutTimeAfterAndCheckInTimeBefore(dto.getRoomId(), dto.getCheckInTime(), dto.getCheckOutTime());
        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Room is already booked");
        }

        return dto;
    }
    public BookingDTO toDTO(Booking booking){
        BookingDTO dto = new BookingDTO();
        dto.setId(booking.getId());
        dto.setUserId(booking.getUser().getId());
        dto.setRoomId(booking.getRoom().getId());
        dto.setCheckInTime(booking.getCheckInTime());
        dto.setCheckOutTime(booking.getCheckOutTime());
        return dto;
    }
}
