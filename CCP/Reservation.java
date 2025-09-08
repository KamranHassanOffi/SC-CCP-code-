package CCP;

import java.util.Date;

class Reservation {
 private Date reservationDate;
 private Date startDate;
 private Date endDate;
 private int number; // reservation number

 public Reservation(Date reservationDate, Date startDate, Date endDate, int number) {
     this.reservationDate = reservationDate;
     this.startDate = startDate;
     this.endDate = endDate;
     this.number = number;
 }

 public static Reservation create(Date reservationDate, Date startDate, Date endDate, int number) {
     return new Reservation(reservationDate, startDate, endDate, number);
 }

 public int getNumber() { return number; }
 public Date getStartDate() { return startDate; }
 public Date getEndDate() { return endDate; }
}

