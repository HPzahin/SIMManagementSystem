/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simmanagementsystem;

/**
 *
 * @author Victus
 */
public class SimCard {

    private Customer customer;
    private String simNumber;
    private String operator;
    private double balance;
    private String packageName;

    public SimCard(Customer customer, String simNumber, String operator, double balance) {

        this.customer = customer;
        this.simNumber = simNumber;
        this.operator = operator;
        this.balance = balance;
        this.packageName = "No Package";
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getSimNumber() {
        return simNumber;
    }

    public String getOperator() {
        return operator;
    }

    public double getBalance() {
        return balance;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public void displayInfo() {

    System.out.println("Customer: " + customer.getName());
    System.out.println("SIM Number: " + simNumber);
    System.out.println("Operator: " + operator);
    System.out.println("Balance: " + balance);
    System.out.println("Package: " + packageName);
}
}
