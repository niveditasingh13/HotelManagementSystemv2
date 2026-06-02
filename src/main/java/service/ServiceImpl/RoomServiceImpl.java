package service.ServiceImpl;

import model.entity.Room;
import repository.IRepository.RoomRepository;
import repository.RepositoryImpl.RoomRepositoryImpl;
import service.IService.IRoomService;

import java.util.List;


public class RoomServiceImpl implements IRoomService {

    private final RoomRepository roomRepository =
            new RoomRepositoryImpl();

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



}
