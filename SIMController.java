/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simmanagementsystem;

/**
 *
 * @author Victus
 */

import java.util.ArrayList;
import java.util.Scanner;
import java.io.IOException;

public class SIMController {

    private ArrayList<SimCard> sims;
    private Scanner sc;

    private RechargeService rechargeService;
    private PackageService packageService;

    public SIMController() {

        sc = new Scanner(System.in);
        sims = new ArrayList<>();

        rechargeService = new RechargeService();
        packageService = new PackageService();

        try {
            sims = FileHandler.loadSims("sim_data.txt");
        } catch (IOException e) {
            System.out.println("File loading error!");
        }
    }

    private SimCard findSim(String number) {

        for (SimCard sim : sims) {

            if (sim.getSimNumber().equals(number)) {
                return sim;
            }
        }

        return null;
    }

   public void registerSim() {

    System.out.print("Enter Customer Name: ");
    String name = sc.nextLine();

    System.out.print("Enter SIM Number: ");
    String number = sc.nextLine();

    if (findSim(number) != null) {
        System.out.println("SIM already exists!");
        return;
    }

    System.out.print("Enter Operator: ");
    String operator = sc.nextLine();

    Customer customer = new Customer(name);

    SimCard sim = new SimCard(
            customer, number, operator, 0
    );

    sims.add(sim);

    System.out.println("SIM Registered Successfully!");
}

    public void showAllSims() {

        if (sims.isEmpty()) {
            System.out.println("No SIM Found!");
            return;
        }

        for (SimCard sim : sims) {
            System.out.println("-------------------");
            sim.displayInfo();
        }
    }

    public void searchSim() {

        System.out.print("Enter SIM Number: ");
        String number = sc.nextLine();

        SimCard sim = findSim(number);

        if (sim != null) {
            sim.displayInfo();
        } else {
            System.out.println("SIM Not Found!");
        }
    }

    public void checkBalance() {

        System.out.print("Enter SIM Number: ");
        String number = sc.nextLine();

        SimCard sim = findSim(number);

        if (sim != null) {
            System.out.println("Balance: " + sim.getBalance());
        } else {
            System.out.println("SIM Not Found!");
        }
    }

    public void rechargeBalance() {

        System.out.print("Enter SIM Number: ");
        String number = sc.nextLine();

        SimCard sim = findSim(number);

        if (sim == null) {
            System.out.println("SIM Not Found!");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        try {
            rechargeService.recharge(sim, amount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void activatePackage() {

        System.out.print("Enter SIM Number: ");
        String number = sc.nextLine();

        SimCard sim = findSim(number);

        if (sim == null) {
            System.out.println("SIM Not Found!");
            return;
        }

        System.out.println("1. 1GB Internet - 20 Tk");
        System.out.println("2. 50 Minutes - 30 Tk");
        System.out.println("3. 100 SMS - 10 Tk");

        System.out.print("Choose Package: ");
        int choice = sc.nextInt();
        sc.nextLine();

        try {
            packageService.activatePackage(sim, choice);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    public void useService(Service service) {

        System.out.print("Enter SIM Number: ");
        String number = sc.nextLine();

        SimCard sim = findSim(number);

        if (sim == null) {
            System.out.println("SIM Not Found!");
            return;
        }

        System.out.print("Enter Minutes or SMS Quantity: ");
        int units = sc.nextInt();
        sc.nextLine();

        if (units <= 0) {
            System.out.println("Invalid Quantity!");
            return;
        }

        double cost = service.calculateCost(units);

        if (sim.getBalance() < cost) {
            System.out.println("Insufficient Balance!");
            return;
        }

        sim.setBalance(sim.getBalance() - cost);

        System.out.println("Service Used Successfully!");
        System.out.println("Cost: " + cost);
        System.out.println("Remaining Balance: "
                + sim.getBalance());
    }

   
public void start() {

    while (true) {

        System.out.println("\n===== SIM MANAGEMENT SYSTEM =====");

        System.out.println("1. Register New SIM");
        System.out.println("2. Show All SIM");
        System.out.println("3. Search SIM");
        System.out.println("4. Check Balance");
        System.out.println("5. Recharge Balance");
        System.out.println("6. Activate Package");
        System.out.println("7. Use Call Service");
        System.out.println("8. Use SMS Service");
        System.out.println("9. Save and Exit");

        System.out.print("Enter Your Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {

            registerSim();

        } else if (choice == 2) {

            showAllSims();

        } else if (choice == 3) {

            searchSim();

        } else if (choice == 4) {

            checkBalance();

        } else if (choice == 5) {

            rechargeBalance();

        } else if (choice == 6) {

            activatePackage();

        } else if (choice == 7) {

            useService(new CallService());

        } else if (choice == 8) {

            useService(new SmsService());

        } else if (choice == 9) {

            try {

                FileHandler.saveSims(sims, "sim_data.txt");

                System.out.println("Data Saved!");
                System.out.println("Thank You!");

            } catch (IOException e) {

                System.out.println("File Saving Error!");
            }

            break;

        } else {

            System.out.println("Invalid Choice!");
        }
    }
}
}