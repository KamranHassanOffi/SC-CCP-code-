package CCP;


class ReserverPayer {
 private String creditCardDetails; // CreditCard assumed as String for now
 private String id;

 public ReserverPayer(String creditCardDetails, String id) {
     this.creditCardDetails = creditCardDetails;
     this.id = id;
 }

 public static ReserverPayer create(String creditCardDetails, String id) {
     return new ReserverPayer(creditCardDetails, id);
 }

 // Getters
 public String getCreditCardDetails() { return creditCardDetails; }
 public String getId() { return id; }
}
