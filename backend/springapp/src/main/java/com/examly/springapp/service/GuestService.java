package com.examly.springapp.service;

import com.examly.springapp.model.Guest;
import java.util.List;

public interface GuestService {
    Guest addGuest(Guest guest);
    List<Guest> getAllGuests();
    Guest getGuestById(int id);
    Guest updateGuest(int id, Guest guest);
    List<Guest> getGuestsByPhone(String phone);
    List<Guest> getGuestByEmail(String email);
}
