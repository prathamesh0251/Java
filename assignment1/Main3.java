package assignment1;

//Interface
interface Operation {
 double PI = 3.142;  // Constant

 void area();
 void volume();
}

//Circle class
class Circle implements Operation {
 double radius;

 Circle(double radius) {
     this.radius = radius;
 }

 public void area() {
     double a = PI * radius * radius;
     System.out.println("Circle Area: " + a);
 }

 public void volume() {
     System.out.println("Circle Volume: Not applicable");
 }
}

//Cylinder class
class Cylinder implements Operation {
 double radius, height;

 Cylinder(double radius, double height) {
     this.radius = radius;
     this.height = height;
 }

 public void area() {
     double a = 2 * PI * radius * (radius + height);
     System.out.println("Cylinder Surface Area: " + a);
 }

 public void volume() {
     double v = PI * radius * radius * height;
     System.out.println("Cylinder Volume: " + v);
 }
}

//Main class
public class Main3 {
 public static void main(String[] args) {
     Circle c = new Circle(5);
     System.out.println("--- Circle ---");
     c.area();
     c.volume();

     Cylinder cy = new Cylinder(3, 7);
     System.out.println("\n--- Cylinder ---");
     cy.area();
     cy.volume();
 }
}
