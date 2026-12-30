package edu.zuj.oop.week12.lecture3;

import java.util.ArrayList;

public class Restaurant {
    private String name;
    private ArrayList<Employee> employees = new ArrayList<>();
    private ArrayList<MenuItem> menu = new ArrayList<>();
    private ArrayList<Table> tables = new ArrayList<>();
    private int nextOrderId = 1;

    public Restaurant() {
    }

    public Restaurant(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    public void removeMenuItem(MenuItem item) {
        menu.remove(item);
    }

    public void showMenu() {
        for (int i = 0; i < menu.size(); i++) {
            System.out.println(menu.get(i).getName() + " - " + menu.get(i).getPrice());
        }
    }

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public void removeEmployee(Employee e) {
        employees.remove(e);
    }

    public void addTable(Table t) {
        tables.add(t);
    }

    public Order createOrder(Table t) {
        Order order = new Order(nextOrderId, t);
        nextOrderId++;
        return order;
    }
}