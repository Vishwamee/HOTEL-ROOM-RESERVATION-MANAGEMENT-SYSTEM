package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    private final List<RoomCategory> categories = new ArrayList<>();
    private int idCounter = 1;

    @Override
    public RoomCategory addRoomCategory(RoomCategory category) {
        category.setCategoryId(idCounter++);
        categories.add(category);
        return category;
    }

    @Override
    public List<RoomCategory> getAllRoomCategories() {
        return categories;
    }

    @Override
    public RoomCategory getRoomCategoryById(int id) {
        return categories.stream()
                .filter(c -> c.getCategoryId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public RoomCategory updateRoomCategory(int id, RoomCategory category) {
        RoomCategory existing = getRoomCategoryById(id);
        if (existing != null) {
            existing.setCategoryName(category.getCategoryName());
            return existing;
        }
        return null;
    }

    @Override
    public RoomCategory getRoomCategoriesById(int id) {
        throw new UnsupportedOperationException("Unimplemented method 'getRoomCategoriesById'");
    }
}
