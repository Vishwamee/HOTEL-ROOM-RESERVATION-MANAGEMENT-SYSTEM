package com.examly.springapp.service;

import com.examly.springapp.model.Room;
import java.util.List;

public interface RoomService {
    Room addRoom(Room room);
    List<Room> getAllRooms();
    Room getRoomById(int id);
    Room updateRoom(int id, Room room);
    List<Room> getRoomByNumber(String roomNumber);
    List<Room> getRoomsByCategoryName(String categoryName);
}
