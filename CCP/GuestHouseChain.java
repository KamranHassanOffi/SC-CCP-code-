package CCP;

import java.util.*;

class GuestHouseChain {
 private List<GuestHouse> guestHouses = new ArrayList<>();

 public Reservation makeReservation(GuestHouse house, Date startDate, Date endDate) {
     return house.createReservation(startDate, endDate);
 }

 public boolean cancelReservation(GuestHouse house, int reservationNumber) {
     return house.cancelReservation(reservationNumber);
 }

 public void checkInGuest(GuestHouse house, Room room, Guest guest) {
     house.checkInGuest(room, guest);
 }

 public void checkOutGuest(GuestHouse house, Room room) {
     house.checkOutGuest(room);
 }

 // Additional checks
 public boolean canMakeReservation() { return true; }
 public boolean canCancelReservation() { return true; }
 public boolean canCheckInGuest() { return true; }
 public boolean canCheckOutGuest() { return true; }

 public void addGuestHouse(GuestHouse house) {
     guestHouses.add(house);
 }
}
