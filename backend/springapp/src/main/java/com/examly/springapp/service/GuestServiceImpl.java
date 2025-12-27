package com.examly.springapp.service;

import com.examly.springapp.model.Guest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GuestServiceImpl implements GuestService {

    private final List<Guest> guests = new ArrayList<>();
    private int idCounter = 1;

    @Override
    public Guest addGuest(Guest guest) {
        guest.setGuestId(idCounter++);
        guests.add(guest);
        return guest;
    }

    @Override
    public List<Guest> getAllGuests() {
        return guests;
    }

    @Override
    public Guest getGuestById(int id) {
        return guests.stream()
                .filter(g -> g.getGuestId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Guest updateGuest(int id, Guest guest) {
        Guest existing = getGuestById(id);
        if (existing != null) {
            existing.setName(guest.getName());
            existing.setPhone(guest.getPhone());
            existing.setEmail(guest.getEmail());
            return existing;
        }
        return null;
    }

    @Override
    public List<Guest> getGuestsByPhone(String phone) {
        return guests.stream()
                .filter(g -> g.getPhone().equals(phone))
                .collect(Collectors.toList());
    }

    @Override
    public List<Guest> getGuestByEmail(String email) {
        return guests.stream()
                .filter(g -> g.getEmail().equals(email))
                .collect(Collectors.toList());
    }
}
