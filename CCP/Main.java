package CCP;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // Create Guest House Chain
        GuestHouseChain chain = new GuestHouseChain();

        // Create a Guest House
        GuestHouse house = new GuestHouse("Sunrise Guest House");
        chain.addGuestHouse(house);

        // Create Room Types
        RoomType deluxe = new RoomType("Deluxe", 5000);
        RoomType standard = new RoomType("Standard", 3000);

        // Add Rooms to Guest House
        Room room101 = new Room(101, deluxe);
        Room room102 = new Room(102, standard);
        house.availableRooms().add(room101);
        house.availableRooms().add(room102);

        // Create a Guest
        Guest guest = new Guest("Kamran Hassan", "Karachi");

        // Make a Reservation with "HowMany" rooms
        HowMany roomsRequested = new HowMany(2);  // guest wants 2 rooms
        Date startDate = new Date(); // today
        Date endDate = new Date(System.currentTimeMillis() + (1000L * 60 * 60 * 24 * 2)); // 2 days later
        Reservation res = chain.makeReservation(house, startDate, endDate);

        System.out.println("Reservation created with number: " + res.getNumber() +
                " for " + roomsRequested.getNumber() + " rooms.");

        // Cancel the Reservation
        boolean cancelled = chain.cancelReservation(house, res.getNumber());
        if (cancelled) {
            System.out.println("Reservation " + res.getNumber() + " cancelled successfully.");
        } else {
            System.out.println("Reservation " + res.getNumber() + " not found.");
        }
    }
}
