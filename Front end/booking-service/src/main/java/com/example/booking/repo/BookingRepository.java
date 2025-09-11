package com.example.booking.repo;

import com.example.booking.model.Booking;
import com.example.booking.model.Enums.BookingStatus;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);
    List<Booking> findByHotelId(Long hotelId);
    List<Booking> findByBookingStatus(BookingStatus status);
    List<Booking> findByHotelIdInAndBookingStatus(Collection<Long> hotelIds, BookingStatus status);

    List<Booking> findAll(Sort sort);

    @Query("SELECT b FROM Booking b WHERE (:userId IS NULL OR b.userId = :userId) " +
            "AND (:hotelId IS NULL OR b.hotelId = :hotelId) " +
            "AND (:status IS NULL OR b.bookingStatus = :status) " +
            "AND (:fromDate IS NULL OR b.bookingDate >= :fromDate) " +
            "AND (:toDate IS NULL OR b.bookingDate <= :toDate)")
    List<Booking> search(
            @Param("userId") Long userId,
            @Param("hotelId") Long hotelId,
            @Param("status") BookingStatus status,
            @Param("fromDate") LocalDateTime fromDate,
            @Param("toDate") LocalDateTime toDate
    );

    @Query("SELECT COUNT(b) > 0 FROM Booking b WHERE b.hotelId = :hotelId AND b.bookingStatus IN (:statuses)")
    boolean existsActiveByHotelId(@Param("hotelId") Long hotelId, @Param("statuses") Collection<BookingStatus> statuses);

    @Query("SELECT COUNT(b) > 0 FROM Booking b WHERE b.roomId = :roomId AND b.bookingStatus IN (:statuses) " +
            "AND ((b.checkInDate < :checkOut) AND (b.checkOutDate > :checkIn))")
    boolean hasOverlappingRoomBookings(@Param("roomId") Long roomId,
                                       @Param("checkIn") LocalDateTime checkIn,
                                       @Param("checkOut") LocalDateTime checkOut,
                                       @Param("statuses") Collection<BookingStatus> statuses);
}

