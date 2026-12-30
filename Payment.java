package edu.zuj.oop.week12.lecture3;

public class Payment {
    private double amount;

    public Payment() {
    }

    public Payment(double amount) {
        this.amount = amount;
    }
    
    public void pay(){}

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Payment{" + "amount=" + amount + '}';
    }
    
    
    
}
