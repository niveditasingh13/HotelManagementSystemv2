package service.IService;

import model.entity.Room;

import java.util.List;

public interface IRoomService {

    Room addRoom(Room room);

    Room updateRoom(Room room);

    void deleteRoom(Long roomId);

    Room getRoom(Long roomId);

    List<Room> getAllRooms();

    List<Room> getAvailableRooms();
}
