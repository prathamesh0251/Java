package assignment;

import java.util.Scanner;
import java.util.Arrays;

class CricketPlayer {
    String name;
    int innings;
    int notOut;
    int runs;
    double average;

    // Constructor
    CricketPlayer(String name, int innings, int notOut, int runs) {
        this.name = name;
        this.innings = innings;
        this.notOut = notOut;
        this.runs = runs;
        this.average = 0.0;
    }

    // Static method to calculate average
    static void calculateAverage(CricketPlayer player) {
        try {
            int timesOut = player.innings - player.notOut;
            if (timesOut <= 0) {
                throw new ArithmeticException("Invalid data for average calculation.");
            }
            player.average = (double) player.runs / timesOut;
        } catch (ArithmeticException e) {
            player.average = 0.0;
            System.out.println("Error for player " + player.name + ": " + e.getMessage());
        }
    }

    // Static method to sort players
    static void sortPlayers(CricketPlayer[] players) {
        Arrays.sort(players, (a, b) -> Double.compare(b.average, a.average));
    }

    // Display method
    void display() {
        System.out.println(name + " - Avg: " + String.format("%.2f", average));
    }
}

public class Cricketplayer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of players: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        CricketPlayer[] players = new CricketPlayer[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nPlayer " + (i + 1) + " details:");

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Innings: ");
            int innings = sc.nextInt();

            System.out.print("Not Out: ");
            int notOut = sc.nextInt();

            System.out.print("Total Runs: ");
            int runs = sc.nextInt();
            sc.nextLine(); // consume newline

            players[i] = new CricketPlayer(name, innings, notOut, runs);
            CricketPlayer.calculateAverage(players[i]);
        }

        // Sort and display
        CricketPlayer.sortPlayers(players);

        System.out.println("\nPlayers sorted by batting average:");
        for (CricketPlayer player : players) {
            player.display();
        }

        sc.close();
    }
}
