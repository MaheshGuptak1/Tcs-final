package com.example.booking.service;

import com.example.booking.model.Booking;
import com.example.booking.model.Enums.BookingStatus;
import com.example.booking.repo.BookingRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking createBooking(Booking booking) {
        validateNewBooking(booking);
        booking.setBookingDate(LocalDateTime.now());
        booking.setBookingStatus(BookingStatus.BOOKED);
        // TODO: integrate with Hotel Service and Room Service for validation and hold
        return bookingRepository.save(booking);
    }

    public List<Booking> search(Long userId, Long hotelId, BookingStatus status, LocalDateTime fromDate, LocalDateTime toDate) {
        return bookingRepository.search(userId, hotelId, status, fromDate, toDate);
    }

    public List<Booking> listForReceptionist() {
        return bookingRepository.findAll(Sort.by(Sort.Direction.DESC, "bookingDate"));
    }

    public List<Booking> getByUser(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    public List<Booking> getByHotel(Long hotelId) {
        return bookingRepository.findByHotelId(hotelId);
    }

    public List<Booking> getByStatus(BookingStatus status) {
        return bookingRepository.findByBookingStatus(status);
    }

    public Optional<Booking> getById(Long id) {
        return bookingRepository.findById(id);
    }

    public Optional<Booking> checkIn(Long bookingId, LocalDateTime actualCheckIn) {
        return updateStatus(bookingId, BookingStatus.CHECKED_IN, actualCheckIn, null);
    }

    public Optional<Booking> checkOut(Long bookingId, LocalDateTime actualCheckOut) {
        return updateStatus(bookingId, BookingStatus.COMPLETED, null, actualCheckOut);
    }

    public Optional<Booking> cancel(Long bookingId) {
        return updateStatus(bookingId, BookingStatus.CANCELLED, null, null);
    }

    public boolean hasActiveBookingsForHotel(Long hotelId) {
        return bookingRepository.existsActiveByHotelId(hotelId, Arrays.asList(BookingStatus.BOOKED, BookingStatus.CHECKED_IN));
    }

    private Optional<Booking> updateStatus(Long bookingId, BookingStatus newStatus, LocalDateTime actualCheckIn, LocalDateTime actualCheckOut) {
        return bookingRepository.findById(bookingId).map(existing -> {
            if (!isValidTransition(existing.getBookingStatus(), newStatus)) {
                throw new IllegalStateException("Invalid status transition from " + existing.getBookingStatus() + " to " + newStatus);
            }
            if (newStatus == BookingStatus.CHECKED_IN) {
                existing.setActualCheckIn(actualCheckIn != null ? actualCheckIn : LocalDateTime.now());
            }
            if (newStatus == BookingStatus.COMPLETED) {
                existing.setActualCheckOut(actualCheckOut != null ? actualCheckOut : LocalDateTime.now());
            }
            existing.setBookingStatus(newStatus);
            return bookingRepository.save(existing);
        });
    }

    private boolean isValidTransition(BookingStatus current, BookingStatus target) {
        if (current == null) return target == BookingStatus.BOOKED;
        switch (current) {
            case BOOKED:
                return target == BookingStatus.CHECKED_IN || target == BookingStatus.CANCELLED;
            case CHECKED_IN:
                return target == BookingStatus.COMPLETED;
            default:
                return false;
        }
    }

    private void validateNewBooking(Booking booking) {
        if (booking.getCheckInDate() == null || booking.getCheckOutDate() == null) {
            throw new IllegalArgumentException("checkInDate and checkOutDate are required");
        }
        if (!booking.getCheckOutDate().isAfter(booking.getCheckInDate())) {
            throw new IllegalArgumentException("checkOutDate must be after checkInDate");
        }
        boolean overlaps = bookingRepository.hasOverlappingRoomBookings(
                booking.getRoomId(),
                booking.getCheckInDate(),
                booking.getCheckOutDate(),
                Arrays.asList(BookingStatus.BOOKED, BookingStatus.CHECKED_IN)
        );
        if (overlaps) {
            throw new IllegalStateException("Room already has an active booking in the given date range");
        }
    }
}

