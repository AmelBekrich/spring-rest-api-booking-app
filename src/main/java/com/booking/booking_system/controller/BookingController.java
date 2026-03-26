package com.booking.booking_system.controller;

import com.booking.booking_system.dto.BookingDTO;
import com.booking.booking_system.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public List<BookingDTO> getBookings() {
        return bookingService.getBookings();
    }

    @PostMapping
    public BookingDTO addBooking(BookingDTO dto) {
        return bookingService.roomBooking(dto);
    }
}
