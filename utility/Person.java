package utility;

import utility.CapitalString;
import java.util.Scanner;

public class Person {
    String name;
    String city;

    void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        name = sc.nextLine();
        System.out.print("Enter city: ");
        city = sc.nextLine();
        sc.close();
    }

    void display() {
        String capitalName = CapitalString.toCapitalFirst(name);
        System.out.println("Person Name: " + capitalName);
        System.out.println("City: " + city);
    }

    public static void main(String[] args) {
        Person p = new Person();
        p.accept();
        p.display();
    }
}
