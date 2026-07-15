package javaInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


interface Bonus {
    double calculateBonus();
}


class Employee {

    private int empId;
    private String name;
    private double salary;

    public Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

   
    public int getEmpId() { return empId; }
    public void setEmpId(int empId) { this.empId = empId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public void displayDetails() {
        System.out.println("ID: " + empId + " | Name: " + name + " | Base Salary: $" + salary);
    }
}

class Developer extends Employee implements Bonus {
    private String programmingLanguage;

    public Developer(int empId, String name, double salary, String programmingLanguage) {
        super(empId, name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    public String getProgrammingLanguage() { return programmingLanguage; }
    public void setProgrammingLanguage(String programmingLanguage) { this.programmingLanguage = programmingLanguage; }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Role: Developer | Language: " + programmingLanguage + " | Bonus: $" + calculateBonus());
    }
}

class Manager extends Employee implements Bonus {
    private int teamSize;

    public Manager(int empId, String name, double salary, int teamSize) {
        super(empId, name, salary);
        this.teamSize = teamSize;
    }

    public int getTeamSize() { return teamSize; }
    public void setTeamSize(int teamSize) { this.teamSize = teamSize; }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.20;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Role: Manager | Team Size: " + teamSize + " | Bonus: $" + calculateBonus());
    }
}


class Intern extends Employee implements Bonus {
    private String university;

    public Intern(int empId, String name, double salary, String university) {
        super(empId, name, salary);
        this.university = university;
    }

    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.05; 
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Role: Intern | University: " + university + " | Bonus: $" + calculateBonus());
    }
}

class SalaryComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee e1, Employee e2) {
        return Double.compare(e2.getSalary(), e1.getSalary());
    }
}

public class CompanyApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Employee> employeeList = new ArrayList<>();

        System.out.print("Enter number of employees to add: ");
        int count = scanner.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Entering details for Employee " + (i + 1) + " ---");
            System.out.print("Select Role (1: Developer, 2: Manager, 3: Intern): ");
            int roleChoice = scanner.nextInt();

            System.out.print("Enter ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Salary: ");
            double salary = scanner.nextDouble();
            scanner.nextLine(); 
            switch (roleChoice) {
                case 1:
                    System.out.print("Enter Programming Language: ");
                    String lang = scanner.nextLine();
                    employeeList.add(new Developer(id, name, salary, lang));
                    break;
                case 2:
                    System.out.print("Enter Team Size: ");
                    int teamSize = scanner.nextInt();
                    employeeList.add(new Manager(id, name, salary, teamSize));
                    break;
                case 3:
                    System.out.print("Enter University Name: ");
                    String uni = scanner.nextLine();
                    employeeList.add(new Intern(id, name, salary, uni));
                    break;
                default:
                    System.out.println("Invalid choice! Skipping this entry.");
            }
        }

        System.out.println("\n================ ALL EMPLOYEES ================");
        for (Employee emp : employeeList) {
            emp.displayDetails();
            System.out.println("----------------------------------------------");
        }

        Collections.sort(employeeList, new SalaryComparator());

        System.out.println("\n========= EMPLOYEES SORTED BY SALARY (DESCENDING) =========");
        for (Employee emp : employeeList) {
            emp.displayDetails();
            System.out.println("----------------------------------------------");
        }

        scanner.close();
    }
}
