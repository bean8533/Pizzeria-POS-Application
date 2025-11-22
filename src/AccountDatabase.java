package src;

import src.Customer;

import java.io.*;

public class AccountDatabase {

    private static final String FILE = "database/accounts.txt";

    public static void saveAccount(Customer acc) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(acc.toString());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Customer loadAccount(String phoneNumber) {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {

            String line;
            while ((line = br.readLine()) != null) {

                String[] parts = line.split(",");
                if (parts.length < 4) continue;

                if (parts[0].equals(phoneNumber)) {

                    return new Customer(
                            parts[0],
                            parts[1],
                            parts[2]
                    );

                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return null; // not found
    }

    public static boolean validateLogin(String phoneNumber, String password) {
        Customer acc = loadAccount(phoneNumber);

        if (acc == null) return false;

        return acc.getPassword().equals(password);
    }
}
