package repository.IRepository;

import model.entity.Room;

public interface RoomRepository
        extends GenericRepository<Room, Long> {

    Room findByRoomNumber(String roomNumber);
}