package service.ServiceImpl;

import model.dto.BookingRequestDTO;
import model.entity.Booking;
import model.entity.Customer;
import model.entity.Room;
import org.springframework.stereotype.Service;
import repository.IRepository.BookingRepository;
import repository.IRepository.CustomerRepository;
import repository.IRepository.RoomRepository;
import repository.RepositoryImpl.BookingRepositoryImpl;
import repository.RepositoryImpl.CustomerRepositoryImpl;
import repository.RepositoryImpl.RoomRepositoryImpl;
import service.IService.IBookingService;

import java.util.List;

@Service
public class BookingServiceImpl implements IBookingService {

    private final BookingRepository bookingRepository =
            new BookingRepositoryImpl();

    private final CustomerRepository customerRepository =
            new CustomerRepositoryImpl();

    private final RoomRepository roomRepository =
            new RoomRepositoryImpl();

    @Override
    public Booking createBooking(
            BookingRequestDTO dto) {

        Customer customer =
                customerRepository.findById(
                                dto.customerId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Customer Not Found"));

        Room room =
                roomRepository.findById(
                                dto.roomId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Room Not Found"));

        if (!"AVAILABLE".equalsIgnoreCase(
                room.getStatus())) {

            throw new RuntimeException(
                    "Room is not available for booking");
        }

        Booking booking = new Booking();

        booking.setCustomer(customer);
        booking.setRoom(room);

        booking.setCheckInDate(
                dto.checkIn());

        booking.setCheckOutDate(
                dto.checkOut());

        booking.setBookingStatus(
                "CONFIRMED");

        Booking savedBooking =
                bookingRepository.save(
                        booking);

        room.setStatus("OCCUPIED");

        roomRepository.update(room);

        return savedBooking;
    }

    @Override
    public void cancelBooking(Long bookingId) {

        Booking booking =
                bookingRepository.findById(
                                bookingId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking Not Found"));

        Room room =
                booking.getRoom();

        room.setStatus("AVAILABLE");

        roomRepository.update(room);

        bookingRepository.delete(
                bookingId);
    }

    @Override
    public Booking getBooking(Long bookingId) {

        return bookingRepository
                .findById(bookingId)
                .orElse(null);
    }

    @Override
    public List<Booking> getAllBookings() {

        return bookingRepository.findAll();
    }

    @Override
    public List<Booking> getBookingsByCustomer(
            Long customerId) {

        return bookingRepository
                .findByCustomerId(customerId);
    }


}
