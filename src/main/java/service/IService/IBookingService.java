package service.IService;

import model.dto.BookingRequestDTO;
import model.entity.Booking;

import java.util.List;

public interface IBookingService {

    Booking createBooking(
            BookingRequestDTO dto);

    void cancelBooking(Long bookingId);

    Booking getBooking(Long bookingId);

    List<Booking> getAllBookings();

    List<Booking> getBookingsByCustomer(Long customerId);
}
