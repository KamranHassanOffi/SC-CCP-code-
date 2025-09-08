package CCP;

class Guest {
 private String name;
 private String addressDetails;

 public Guest(String name, String addressDetails) {
     this.name = name;
     this.addressDetails = addressDetails;
 }

 public static Guest create(String name, String addressDetails) {
     return new Guest(name, addressDetails);
 }

 public String getName() { return name; }
 public String getAddressDetails() { return addressDetails; }
}
