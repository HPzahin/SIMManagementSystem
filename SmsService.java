/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simmanagementsystem;

/**
 *
 * @author Victus
 */
public class SmsService extends Service {

    @Override
    public double calculateCost(int sms) {

        return sms * 0.50;
    }
}
