package repository.IRepository;

import model.entity.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends GenericRepository<Booking, Long>{

    Booking save(Booking booking);

    //List<Booking> findByCustomer(Long customerId);
    Booking update(Booking booking);

    void delete(Long bookingId);

    Optional<Booking> findById(Long bookingId);

    List<Booking> findAll();

    List<Booking> findByCustomerId(Long customerId);
    boolean existsByRoomId(Long roomId);
}
