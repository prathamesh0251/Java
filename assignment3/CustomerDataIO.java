package assignment3;

import java.io.*;
import java.util.Scanner;

public class CustomerDataIO {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fileName = "customers.dat";

        // Step 1: Write customer data to file
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(fileName))) {
            System.out.print("Enter number of customers: ");
            int n = scanner.nextInt();
            scanner.nextLine(); // consume newline

            for (int i = 0; i < n; i++) {
                System.out.println("Enter details for customer " + (i + 1) + ":");

                System.out.print("Customer ID: ");
                int c_id = scanner.nextInt();
                scanner.nextLine(); // consume newline

                System.out.print("Customer Name: ");
                String cname = scanner.nextLine();

                System.out.print("Address: ");
                String address = scanner.nextLine();

                System.out.print("Mobile No: ");
                String mobile_no = scanner.nextLine();

                // Write each field
                dos.writeInt(c_id);
                dos.writeUTF(cname);
                dos.writeUTF(address);
                dos.writeUTF(mobile_no);
            }

            System.out.println("\nCustomer details saved successfully to " + fileName + "\n");

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        // Step 2: Read customer data from file
        try (DataInputStream dis = new DataInputStream(new FileInputStream(fileName))) {
            System.out.println("Reading customer details from file:");

            int count = 1;
            while (dis.available() > 0) {
                int c_id = dis.readInt();
                String cname = dis.readUTF();
                String address = dis.readUTF();
                String mobile_no = dis.readUTF();

                System.out.println("\nCustomer " + count++);
                System.out.println("ID: " + c_id);
                System.out.println("Name: " + cname);
                System.out.println("Address: " + address);
                System.out.println("Mobile No: " + mobile_no);
            }

        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }

        scanner.close();
    }
}
