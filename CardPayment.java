package edu.zuj.oop.week12.lecture3;

public class CardPayment extends Payment{

    public CardPayment() {
    }

    public CardPayment(double amount) {
        super(amount);
    }
    
     public void pay(){
        System.out.println("paid " + getAmount() + " by card");}
    
}
