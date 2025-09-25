package assignment1;

import java.util.Scanner;

class Account {
    int accno;
    String accname;
    double balance;

    // Constructor
    Account(int accno, String accname, double balance) {
        this.accno = accno;
        this.accname = accname;
        this.balance = balance;
    }

    // Method to display account details
    void display() {
        System.out.println("Acc No: " + accno + ", Name: " + accname + ", Balance: " + balance);
    }

    // Static method to sort accounts based on balance
    public static void sortAccount(Account[] accounts) {
        int n = accounts.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (accounts[j].balance > accounts[j + 1].balance) {
                    // Swap
                    Account temp = accounts[j];
                    accounts[j] = accounts[j + 1];
                    accounts[j + 1] = temp;
                }
            }
        }
    }
}

public class Accountsort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of accounts: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline

        Account[] accounts = new Account[n];

        // Input account details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Account " + (i + 1));
            System.out.print("Account Number: ");
            int accno = sc.nextInt();
            sc.nextLine(); // Consume newline

            System.out.print("Account Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Balance: ");
            double balance = sc.nextDouble();
            sc.nextLine(); // Consume newline

            accounts[i] = new Account(accno, name, balance);
        }

        // Sort accounts by balance
        Account.sortAccount(accounts);

        // Display sorted accounts
        System.out.println("\nAccounts sorted by balance:");
        for (Account acc : accounts) {
            acc.display();
        }

        sc.close();
    }
}
