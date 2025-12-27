package com.examly.springapp.controller;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    @Autowired
    private RoomCategoryService roomCategoryService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> addRoomCategory(@RequestBody(required = false) RoomCategory category) {
        if (category == null) {
            return ResponseEntity.badRequest().build();
        }
        RoomCategory saved = roomCategoryService.addRoomCategory(category);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAllRoomCategories() {
        List<RoomCategory> categories = roomCategoryService.getAllRoomCategories();
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRoomCategoryById(@PathVariable int id) {
        RoomCategory category = roomCategoryService.getRoomCategoryById(id);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Room category not found");
        }
        return ResponseEntity.ok(category);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateRoomCategory(@PathVariable int id, @RequestBody(required = false) RoomCategory category) {
        if (category == null) {
            return ResponseEntity.badRequest().build();
        }
        RoomCategory updated = roomCategoryService.updateRoomCategory(id, category);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Room category not found");
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRoomCategory(@PathVariable int id) {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<?> getRoomCategoriesWithPagination(@PathVariable int page, @PathVariable int size) {
        List<RoomCategory> categories = roomCategoryService.getAllRoomCategories();
        Pageable pageable = PageRequest.of(page, size);
        int start = Math.min((int) pageable.getOffset(), categories.size());
        int end = Math.min(start + pageable.getPageSize(), categories.size());
        Page<RoomCategory> pageResult = new PageImpl<>(categories.subList(start, end), pageable, categories.size());
        return ResponseEntity.ok(pageResult);
    }
}
