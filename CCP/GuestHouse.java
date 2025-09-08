package CCP;

import java.util.*;

class GuestHouse {
 private String name;
 private List<Reservation> reservations = new ArrayList<>();
 private List<Room> rooms = new ArrayList<>();

 public GuestHouse(String name) {
     this.name = name;
 }

 public Reservation createReservation(Date startDate, Date endDate) {
     Reservation r = new Reservation(new Date(), startDate, endDate, reservations.size() + 1);
     reservations.add(r);
     return r;
 }

 public boolean cancelReservation(int reservationNumber) {
     return reservations.removeIf(r -> r.getNumber() == reservationNumber);
 }

 public void checkInGuest(Room room, Guest guest) {
     if (!room.isOccupied()) {
         room.createGuest(guest);
     }
 }

 public void checkOutGuest(Room room) {
     if (room.isOccupied()) {
         room.checkOut();
     }
 }

 public List<Room> availableRooms() {
     List<Room> free = new ArrayList<>();
     for (Room r : rooms) {
         if (!r.isOccupied()) free.add(r);
     }
     return free;
 }
}

