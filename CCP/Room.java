package CCP;


class Room {
 private int number;
 private boolean occupied;
 private Guest occupant;
 private RoomType type;

 public Room(int number, RoomType type) {
     this.number = number;
     this.type = type;
     this.occupied = false;
 }

 public void createGuest(Guest guest) {
     this.occupant = guest;
     this.occupied = true;
 }

 public void checkOut() {
     this.occupant = null;
     this.occupied = false;
 }

 public boolean isOccupied() { return occupied; }
 public int getNumber() { return number; }
 public RoomType getType() { return type; }
}

