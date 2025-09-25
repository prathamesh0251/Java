package assignment1;

//Base class: Point
class Point {
 protected int x;
 protected int y;

 // Default constructor
 public Point() {
     this.x = 0;
     this.y = 0;
 }

 // Parameterized constructor
 public Point(int x, int y) {
     this.x = x;
     this.y = y;
 }

 // Display method
 public void display() {
     System.out.println("Point: (" + x + ", " + y + ")");
 }
}

//Subclass: ColorPoint
class ColorPoint extends Point {
 private String color;

 // Default constructor
 public ColorPoint() {
     super(); // Calls default constructor of Point
     this.color = "Black";
 }

 // Parameterized constructor
 public ColorPoint(int x, int y, String color) {
     super(x, y); // Calls parameterized constructor of Point
     this.color = color;
 }

 // Override display method
 @Override
 public void display() {
     System.out.println("ColorPoint: (" + x + ", " + y + "), Color: " + color);
 }
}

//Subclass: Point3D
class Point3D extends Point {
 private int z;

 // Default constructor
 public Point3D() {
     super(); // Calls default constructor of Point
     this.z = 0;
 }

 // Parameterized constructor
 public Point3D(int x, int y, int z) {
     super(x, y); // Calls parameterized constructor of Point
     this.z = z;
 }

 // Override display method
 @Override
 public void display() {
     System.out.println("Point3D: (" + x + ", " + y + ", " + z + ")");
 }
}

//Example Usage (Main class)
public class PointHierarchy {
 public static void main(String[] args) {
     Point p1 = new Point();
     Point p2 = new Point(5, 10);
     ColorPoint cp1 = new ColorPoint();
     ColorPoint cp2 = new ColorPoint(1, 2, "Red");
     Point3D p3d1 = new Point3D();
     Point3D p3d2 = new Point3D(7, 8, 9);

     p1.display();
     p2.display();
     cp1.display();
     cp2.display();
     p3d1.display();
     p3d2.display();
 }
}