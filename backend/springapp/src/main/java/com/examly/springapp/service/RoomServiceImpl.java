package com.examly.springapp.service;

import com.examly.springapp.model.Room;
import com.examly.springapp.model.RoomCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoomServiceImpl implements RoomService {

    private final List<Room> rooms = new ArrayList<>();
    private int idCounter = 1;
    
    @Autowired
    private RoomCategoryService roomCategoryService;

    @Override
    public Room addRoom(Room room) {
        room.setRoomId(idCounter++);
        // If room has a category with an ID, fetch the actual category
        if (room.getRoomCategory() != null && room.getRoomCategory().getCategoryId() > 0) {
            RoomCategory actualCategory = roomCategoryService.getRoomCategoryById(room.getRoomCategory().getCategoryId());
            room.setRoomCategory(actualCategory);
        }
        rooms.add(room);
        return room;
    }

    @Override
    public List<Room> getAllRooms() {
        return rooms;
    }

    @Override
    public Room getRoomById(int id) {
        return rooms.stream()
                .filter(r -> r.getRoomId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Room updateRoom(int id, Room room) {
        Room existing = getRoomById(id);
        if (existing != null) {
            existing.setRoomNumber(room.getRoomNumber());
            existing.setPricePerNight(room.getPricePerNight());
            existing.setAvailable(room.isAvailable());
            // If room has a category with an ID, fetch the actual category
            if (room.getRoomCategory() != null && room.getRoomCategory().getCategoryId() > 0) {
                RoomCategory actualCategory = roomCategoryService.getRoomCategoryById(room.getRoomCategory().getCategoryId());
                existing.setRoomCategory(actualCategory);
            } else {
                existing.setRoomCategory(room.getRoomCategory());
            }
            return existing;
        }
        return null;
    }

    @Override
    public List<Room> getRoomByNumber(String roomNumber) {
        return rooms.stream()
                .filter(r -> r.getRoomNumber().equals(roomNumber))
                .collect(Collectors.toList());
    }

    @Override
    public List<Room> getRoomsByCategoryName(String categoryName) {
        return rooms.stream()
                .filter(r -> r.getRoomCategory() != null && 
                        r.getRoomCategory().getCategoryName() != null && 
                        r.getRoomCategory().getCategoryName().equals(categoryName))
                .collect(Collectors.toList());
    }
}
