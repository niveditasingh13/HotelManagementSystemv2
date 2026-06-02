package main;

import model.entity.Room;
import repository.IRepository.RoomRepository;
import repository.RepositoryImpl.RoomRepositoryImpl;

public class MainApplication {


    static void main() {

        RoomRepository roomRepository =
                new RoomRepositoryImpl();

        Room room = new Room();

        room.setRoomNumber("101");
        room.setPricePerNight(2500.0);

        roomRepository.save(room);

        System.out.println("Room Saved");

    }


}
