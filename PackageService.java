/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package simmanagementsystem;

public class PackageService {

    public void activatePackage(SimCard sim, int choice) {

        double cost = 0;
        String packageName = "";

        if (choice == 1) {

            cost = 20;
            packageName = "1GB Internet";

        } else if (choice == 2) {

            cost = 30;
            packageName = "50 Minutes";

        } else if (choice == 3) {

            cost = 10;
            packageName = "100 SMS";

        } else {

            System.out.println("Invalid Package!");
            return;
        }

        if (sim.getBalance() < cost) {

            throw new IllegalStateException(
                    "Insufficient Balance!"
            );
        }

        sim.setBalance(sim.getBalance() - cost);
        sim.setPackageName(packageName);

        System.out.println("Package Activated!");
        System.out.println("Package: " + packageName);
        System.out.println("Remaining Balance: "
                + sim.getBalance());
    }
}
