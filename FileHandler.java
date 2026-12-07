/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simmanagementsystem;

/**
 *
 * @author Victus
 */
import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    public static void saveSims(
            ArrayList<SimCard> sims, String fileName)throws IOException {

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            for (SimCard sim : sims) {

                writer.println(sim.getCustomer().getName() + "|" + sim.getSimNumber() + "|" + sim.getOperator() + "|" + sim.getBalance() + "|" + sim.getPackageName());
            }
        }
    }

    public static ArrayList<SimCard> loadSims(String fileName) throws IOException {
  
        ArrayList<SimCard> sims = new ArrayList<>();

        File file = new File(fileName);

        if (!file.exists()) {
            return sims;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 6) {
                        continue;
                    }

                    Customer customer =
                        new Customer(data[0]);

                    SimCard sim = new SimCard(
                        customer,
                        data[2],
                        data[3],
                        Double.parseDouble(data[4])
                    );

                    sim.setPackageName(data[5]);

                    sims.add(sim);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid data skipped.");
                }
            }
        }

        return sims;
    }
}