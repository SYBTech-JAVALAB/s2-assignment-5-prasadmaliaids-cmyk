import java.util.Scanner;

// Parent Class
class Employee {
    String name;
    double salary;

    // Constructor
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

// Child Class - Manager
class Manager extends Employee {

    Manager(String name, double salary) {
        super(name, salary); // calling parent constructor
    }

    @Override
    void display() {
        System.out.println("Role: Manager");
        super.display();
    }
}

// Child Class - Developer
class Developer extends Employee {

    Developer(String name, double salary) {
        super(name, salary);
    }

    @Override
    void display() {
        System.out.println("Role: Developer");
        super.display();
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter name: ");
            String name = sc.nextLine();

            if (name.isEmpty()) {
                throw new Exception("Name cannot be empty!");
            }

            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();

            if (salary < 0) {
                throw new Exception("Salary cannot be negative!");
            }

            sc.nextLine(); // clear buffer

            System.out.print("Enter role (Manager/Developer): ");
            String role = sc.nextLine();

            Employee emp;

            if (role.equalsIgnoreCase("Manager")) {
                emp = new Manager(name, salary);
            } else if (role.equalsIgnoreCase("Developer")) {
                emp = new Developer(name, salary);
            } else {
                throw new Exception("Invalid role entered!");
            }

            System.out.println("\nEmployee Details:");
            emp.display();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}