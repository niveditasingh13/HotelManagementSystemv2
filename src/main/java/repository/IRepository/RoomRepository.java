package repository.IRepository;

import model.entity.Room;

import java.util.List;

public interface RoomRepository
        extends GenericRepository<Room, Long> {

    Room findByRoomNumber(String roomNumber);

    List<Room> findAvailableRooms();
}