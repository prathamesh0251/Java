package assignment1;// Superclass
class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

class Developer extends Employee {
    String projectName;

    Developer(String name, double salary, String projectName) {
        super(name, salary);
        this.projectName = projectName;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Project Name: " + projectName);
    }
}

class Programmer extends Developer {
    String progLanguage;

    Programmer(String name, double salary, String projectName, String progLanguage) {
        super(name, salary, projectName);
        this.progLanguage = progLanguage;
    }
}

public class Main4 {
    public static void main(String[] args) {
        Developer dev = new Developer("Alice", 70000, "Inventory System");
        dev.display();
    }
}
