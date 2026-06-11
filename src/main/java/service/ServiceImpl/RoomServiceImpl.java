package service.ServiceImpl;

import model.entity.Room;
import org.springframework.stereotype.Service;
import repository.IRepository.RoomRepository;
import repository.RepositoryImpl.RoomRepositoryImpl;
import service.IService.IRoomService;
import repository.IRepository.BookingRepository;
import repository.RepositoryImpl.BookingRepositoryImpl;

import java.util.List;


@Service
public class RoomServiceImpl implements IRoomService {

    private final RoomRepository roomRepository =
            new RoomRepositoryImpl();
    private final BookingRepository bookingRepository =
            new BookingRepositoryImpl();

    @Override
    public Room addRoom(Room room) {

        Room existing =
                roomRepository.findByRoomNumber(
                        room.getRoomNumber());

        if(existing != null) {

            throw new RuntimeException(
                    "Room Number Already Exists");
        }

        return roomRepository.save(room);
    }

    @Override
    public Room updateRoom(Room room) {

        return roomRepository.update(room);
    }

    @Override
    public void deleteRoom(Long roomId) {

        if(bookingRepository.existsByRoomId(roomId))
        {
            throw new RuntimeException(
                    "Cannot delete room because bookings exist");
        }
        roomRepository.delete(roomId);
    }
    @Override
    public Room getRoom(Long roomId) {

        return roomRepository
                .findById(roomId)
                .orElse(null);
    }

    @Override
    public List<Room> getAllRooms() {

        return roomRepository.findAll();
    }

    @Override
    public List<Room> getAvailableRooms() {

        return roomRepository.findAvailableRooms();
    }



}
