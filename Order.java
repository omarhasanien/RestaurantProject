package edu.zuj.oop.week12.lecture3;

import java.util.ArrayList;

public class Order {
  private int orderId;
  private Table table;
  private Customer customer;
  private Payment payment;
  private ArrayList<OrderItem> items = new ArrayList<>();

  public Order() {
  }

  public Order(int orderId, Table table) {
    this.orderId = orderId;
    this.table = table;
    }

  public int getOrderId() {
    return orderId;
    }

  public void setOrderId(int orderId) {
    this.orderId = orderId;
    }

    public Table getTable() {
        return table;
    }

    public void setTable(Table table) {
        this.table = table;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public void setItems(ArrayList<OrderItem> items) {
        this.items = items;
    }

    public void addItem(MenuItem item, int qty) {
        OrderItem orderItem = new OrderItem(item, qty);
        items.add(orderItem);
    }

    public double calculateTotal(double tax, double discount) {
        double total = 0;
        for (int i = 0; i < items.size(); i++) {
            total = total + items.get(i).getSubtotal();
        }
        return total + tax - discount;
    }

    @Override
    public String toString() {
        return "Order{" + "orderId=" + orderId + ", table=" + table + ", customer=" + customer + ", payment=" + payment + ", items=" + items + '}';
    }
}