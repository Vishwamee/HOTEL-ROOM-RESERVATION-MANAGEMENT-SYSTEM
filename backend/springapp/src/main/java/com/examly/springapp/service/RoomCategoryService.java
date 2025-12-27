package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import java.util.List;
public interface RoomCategoryService {
    RoomCategory addRoomCategory(RoomCategory category);
    List<RoomCategory> getAllRoomCategories();
    RoomCategory getRoomCategoriesById(int id);
    RoomCategory updateRoomCategory(int id, RoomCategory category);
    RoomCategory getRoomCategoryById(int id);

}
