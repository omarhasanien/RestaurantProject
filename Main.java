package edu.zuj.oop.week12.lecture3;

public class Main {
    public static void main(String[] args) {
    Restaurant restaurant = new Restaurant("My Restaurant");

    Food burger = new Food("Burger", 5);
    Drink cola = new Drink("Cola", 1);
    restaurant.addMenuItem(burger);
    restaurant.addMenuItem(cola);

    restaurant.addEmployee(new Waiter("Ali", 350));
    restaurant.addEmployee(new Chef("Sami", 450));

    Table table1 = new Table(1);
    restaurant.addTable(table1);

    restaurant.showMenu();

    Order order = restaurant.createOrder(table1);
    order.setCustomer(new Customer("Ahmad"));
    order.addItem(burger, 5);
    order.addItem(cola, 5);

    double total = order.calculateTotal(2, 1);
    System.out.println("Total: " + total);

    Payment payment = new CardPayment(total);
    order.setPayment(payment);
    payment.pay();
    }
}