package com.examly.springapp.controller;

import com.examly.springapp.model.Guest;
import com.examly.springapp.service.GuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guests")
public class GuestController {

    @Autowired
    private GuestService guestService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> addGuest(@RequestBody(required = false) Guest guest) {
        if (guest == null) {
            return ResponseEntity.badRequest().build();
        }
        Guest saved = guestService.addGuest(guest);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAllGuests() {
        List<Guest> guests = guestService.getAllGuests();
        if (guests.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(guests);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getGuestById(@PathVariable int id) {
        Guest guest = guestService.getGuestById(id);
        if (guest == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Guest not found");
        }
        return ResponseEntity.ok(guest);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateGuest(@PathVariable int id, @RequestBody(required = false) Guest guest) {
        if (guest == null) {
            return ResponseEntity.badRequest().build();
        }
        Guest updated = guestService.updateGuest(id, guest);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Guest not found");
        }
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getGuestsByPhone(@PathVariable String phone) {
        List<Guest> guests = guestService.getGuestsByPhone(phone);
        if (guests.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No guest found with phone: " + phone);
        }
        return ResponseEntity.ok(guests);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getGuestByEmail(@PathVariable String email) {
        List<Guest> guests = guestService.getGuestByEmail(email);
        if (guests.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(guests);
    }
}
