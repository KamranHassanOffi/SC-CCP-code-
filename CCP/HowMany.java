package CCP;

class HowMany {
 private int number;

 public HowMany(int number) {
     this.number = number;
 }

 public int getNumber() {
     return number;
 }

 public void setNumber(int number) {
     this.number = number;
 }

 @Override
 public String toString() {
     return "HowMany{" +
             "number=" + number +
             '}';
 }
}
