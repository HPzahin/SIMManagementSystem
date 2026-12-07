/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simmanagementsystem;

/**
 *
 * @author Victus
 */
public class RechargeService {

    public void recharge(SimCard sim, double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Invalid recharge amount!"
            );
        }

        sim.setBalance(sim.getBalance() + amount);

        System.out.println("Recharge Successful!");
        System.out.println("New Balance: " + sim.getBalance());
    }
}
