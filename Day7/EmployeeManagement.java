package day6;

import java.util.ArrayList;
import java.util.Scanner;

class Employee {

    String name;
    int age;
    double salary;
    String designation;

    Employee(String name, int age, double salary, String designation) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.designation = designation;
    }
}

public class EmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Employee> employees = new ArrayList<>();

        while (true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Enter Employee");
            System.out.println("2. Display Employee Details");
            System.out.println("3. Update Salary");
            System.out.println("4. Exit");

            int choice;

            // Choice validation
            while (true) {

                try {

                    System.out.print("Enter your choice: ");
                    choice = Integer.parseInt(sc.nextLine());

                    if (choice >= 1 && choice <= 4) {
                        break;
                    }

                    System.out.println("Enter only 1 to 4.");

                } catch (Exception e) {

                    System.out.println("Invalid input! Enter a number.");
                }
            }

            switch (choice) {

            case 1:

                System.out.print("Enter name: ");
                String name = sc.nextLine();

                int age;

                // Age validation
                while (true) {

                    try {

                        System.out.print("Enter age: ");
                        age = Integer.parseInt(sc.nextLine());

                        if (age > 0) {
                            break;
                        }

                        System.out.println("Age must be greater than 0.");

                    } catch (Exception e) {

                        System.out.println("Invalid age! Enter a number.");
                    }
                }

                String designation;

                // Designation validation
                while (true) {

                    System.out.print(
                        "Enter designation (Programmer/Manager/Tester): "
                    );

                    designation = sc.nextLine();

                    if (designation.equalsIgnoreCase("Programmer")
                            || designation.equalsIgnoreCase("Manager")
                            || designation.equalsIgnoreCase("Tester")) {

                        break;

                    } else {

                        System.out.println(
                            "Invalid designation! Please enter Programmer, Manager or Tester."
                        );
                    }
                }

                double salary;

                // Assign salary automatically
                if (designation.equalsIgnoreCase("Programmer")) {

                    salary = 20000;

                } else if (designation.equalsIgnoreCase("Manager")) {

                    salary = 25000;

                } else {

                    salary = 15000;
                }

                employees.add(
                    new Employee(name, age, salary, designation)
                );

                System.out.println(
                    "Employee added successfully!"
                );

                break;


            case 2:

                if (employees.isEmpty()) {

                    System.out.println(
                        "No employees available."
                    );

                } else {

                    System.out.println(
                        "\n===== EMPLOYEE DETAILS ====="
                    );

                    for (Employee e : employees) {

                        System.out.println("Name        : " + e.name);
                        System.out.println("Age         : " + e.age);
                        System.out.println("Salary      : ₹" + e.salary);
                        System.out.println(
                            "Designation : " + e.designation
                        );

                        System.out.println(
                            "-----------------------------"
                        );
                    }
                }

                break;


            case 3:

                if (employees.isEmpty()) {

                    System.out.println(
                        "No employees available."
                    );

                    break;
                }

                System.out.print(
                    "Enter the name: "
                );

                String searchName = sc.nextLine();

                Employee found = null;

                for (Employee e : employees) {

                    if (e.name.equalsIgnoreCase(searchName)) {

                        found = e;
                        break;
                    }
                }

                if (found == null) {

                    System.out.println(
                        "Employee not found."
                    );

                } else {

                    System.out.println(
                        "Current salary: ₹" + found.salary
                    );

                    double percentage;

                    // Percentage validation
                    while (true) {

                        try {

                            System.out.print(
                                "Enter percentage to increase (1-10): "
                            );

                            percentage =
                                Double.parseDouble(sc.nextLine());

                            if (percentage >= 1 && percentage <= 10) {
                                break;
                            }

                            System.out.println(
                                "Percentage must be between 1 and 10."
                            );

                        } catch (Exception e) {

                            System.out.println(
                                "Invalid percentage! Enter a number."
                            );
                        }
                    }

                    double increase =
                        found.salary * percentage / 100;

                    found.salary =
                        found.salary + increase;

                    System.out.println(
                        "Salary updated successfully!"
                    );

                    System.out.println(
                        "Increased by: " + percentage + "%"
                    );

                    System.out.println(
                        "New salary: ₹" + found.salary
                    );
                }

                break;


            case 4:

                System.out.println(
                    "Program ended."
                );

                sc.close();
                return;
            }
        }
    }
}