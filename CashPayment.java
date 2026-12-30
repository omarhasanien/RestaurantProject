package edu.zuj.oop.week12.lecture3;

public class CashPayment extends Payment{

    public CashPayment() {
    }

    public CashPayment(double amount) {
        super(amount);
    }

    public void pay(){
        System.out.println("paid " + getAmount() + " by cash");}
    
    
    
}
