package OOps.Encapsulation;


class AtmBalnace {
 public static void main(String[] args) {
    Atm a1 = new Atm();
    a1.setbalance(-1500);
    System.out.println(a1.getbalance());
 }
}
class Atm{
 private int balance;
 public void setbalance(int balance){
     if(balance > 0){
     this.balance = balance;
     } else {
         System.out.print("This is invalid "); // output me default value 0 ayega joki int ka default value hai
     }
 }
 public int getbalance(){
     return balance;
 }
}