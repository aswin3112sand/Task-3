import java.util.Scanner;

// Interface
interface Taxable {
    double salesTax = 0.07;         // 7%
    double incomeTax = 0.105;       // 10.5%
    void calcTax();                 // Abstract Method
}

// Employee Class
class Employee implements Taxable {
    int empId;
    String name;
    double salary;

    Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    public void calcTax() {
        double tax = salary * incomeTax;
        System.out.println("Employee Income Tax: ₹" + tax);
    }
}

// Product Class
class Product implements Taxable {
    int pid;
    double price;
    int quantity;

    Product(int pid, double price, int quantity) {
        this.pid = pid;
        this.price = price;
        this.quantity = quantity;
    }

    public void calcTax() {
        double tax = price * salesTax;
        System.out.println("Product Sales Tax on Unit Price: ₹" + tax);
    }
}

// Main Class
public class DriverMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Employee Input
        System.out.println("Enter Employee ID, Name, and Salary:");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        String name = sc.nextLine();
        double salary = sc.nextDouble();
        Employee emp = new Employee(id, name, salary);
        emp.calcTax();

        // Product Input
        System.out.println("\nEnter Product ID, Price, and Quantity:");
        int pid = sc.nextInt();
        double price = sc.nextDouble();
        int qty = sc.nextInt();
        Product prod = new Product(pid, price, qty);
        prod.calcTax();
        
        sc.close();
    }
}
