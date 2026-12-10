
import java.util.Scanner;

// ==========================================
// 1. PAYABLE INTERFACE
// ==========================================
interface Payable {

    double calculateMonthlyPay();
}

// ==========================================
// 2. ABSTRACT EMPLOYEE CLASS
// ==========================================
abstract class Employee implements Payable {

    private final int employeeId;
    private String employeeName;
    private String department;

    // Constructor
    public Employee(int employeeId, String employeeName,
                    String department) {

        if (employeeId <= 0) {
            throw new IllegalArgumentException(
                    "Employee ID must be positive."
            );
        }

        if (employeeName == null || employeeName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Employee Name cannot be null or empty."
            );
        }

        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Department Name cannot be null or empty."
            );
        }

        this.employeeId = employeeId;
        this.employeeName = employeeName.trim();
        this.department = department.trim();
    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    // Display employee details
    public void displayDetails() {

        System.out.println("Employee ID     : " + employeeId);
        System.out.println("Employee Name   : " + employeeName);
        System.out.println("Department Name : " + department);
    }

    // Abstract method
    @Override
    public abstract double calculateMonthlyPay();
}

// ==========================================
// 3. FULL-TIME EMPLOYEE CLASS
// ==========================================
class FullTimeEmployee extends Employee {

    private double basicSalary;
    private double hraPercentage;
    private double otherAllowance;

    // Constructor
    public FullTimeEmployee(int employeeId,
                            String employeeName,
                            String department,
                            double basicSalary,
                            double hraPercentage,
                            double otherAllowance) {

        // Parent constructor
        super(employeeId, employeeName, department);

        if (!Double.isFinite(basicSalary) || basicSalary < 0) {
            throw new IllegalArgumentException(
                    "Basic salary cannot be negative or invalid."
            );
        }

        if (!Double.isFinite(hraPercentage)
                || hraPercentage < 0
                || hraPercentage > 100) {

            throw new IllegalArgumentException(
                    "HRA percentage must be between 0 and 100."
            );
        }

        if (!Double.isFinite(otherAllowance)
                || otherAllowance < 0) {

            throw new IllegalArgumentException(
                    "Other allowance cannot be negative or invalid."
            );
        }

        this.basicSalary = basicSalary;
        this.hraPercentage = hraPercentage;
        this.otherAllowance = otherAllowance;
    }

    // Calculate monthly salary
    @Override
    public double calculateMonthlyPay() {

        double hra = basicSalary * hraPercentage / 100;

        return basicSalary + hra + otherAllowance;
    }

    // Display full-time employee details
    @Override
    public void displayDetails() {

        System.out.println("\n----- FULL-TIME EMPLOYEE DETAILS -----");

        super.displayDetails();

        System.out.println("Basic Salary    : " + basicSalary);
        System.out.println("HRA Percentage  : " + hraPercentage + "%");
        System.out.println("Other Allowance : " + otherAllowance);

        double hra = basicSalary * hraPercentage / 100;

        System.out.println("HRA Amount      : " + hra);

        System.out.printf(
                "Monthly Pay     : %.2f%n",
                calculateMonthlyPay()
        );
    }
}

// ==========================================
// 4. CONTRACT EMPLOYEE CLASS
// ==========================================
class ContractEmployee extends Employee {

    private double dailyRate;
    private int payableDays;

    // Constructor
    public ContractEmployee(int employeeId,
                            String employeeName,
                            String department,
                            double dailyRate,
                            int payableDays) {

        // Parent constructor
        super(employeeId, employeeName, department);

        if (!Double.isFinite(dailyRate) || dailyRate < 0) {

            throw new IllegalArgumentException(
                    "Daily rate cannot be negative or invalid."
            );
        }

        if (payableDays < 0 || payableDays > 30) {

            throw new IllegalArgumentException(
                    "Payable days must be between 0 and 30."
            );
        }

        this.dailyRate = dailyRate;
        this.payableDays = payableDays;
    }

    // Calculate monthly salary
    @Override
    public double calculateMonthlyPay() {

        return dailyRate * payableDays;
    }

    // Display contract employee details
    @Override
    public void displayDetails() {

        System.out.println("\n----- CONTRACT EMPLOYEE DETAILS -----");

        super.displayDetails();

        System.out.println("Daily Rate      : " + dailyRate);
        System.out.println("Payable Days    : " + payableDays);

        System.out.printf(
                "Monthly Pay     : %.2f%n",
                calculateMonthlyPay()
        );
    }
}

// ==========================================
// 5. MAIN APPLICATION CLASS
// ==========================================
public class Main {

    private static final int MAX_EMPLOYEES = 100;

    private static final Scanner scanner =
            new Scanner(System.in);

    // Fixed-size Employee array
    private static final Employee[] employees =
            new Employee[MAX_EMPLOYEES];

    private static int employeeCount = 0;

    // ======================================
    // MAIN METHOD
    // ======================================
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("     EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("========================================");

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addFullTimeEmployee();
                    break;

                case 2:
                    addContractEmployee();
                    break;

                case 3:
                    viewAllEmployees();
                    break;

                case 4:
                    searchEmployee();
                    break;

                case 5:
                    calculateEmployeePayroll();
                    break;

                case 6:
                    displayEmployeeCount();
                    break;

                case 7:
                    System.out.println(
                            "\nThank you for using Employee Management System."
                    );

                    running = false;
                    break;

                default:
                    System.out.println(
                            "\nInvalid menu choice. Please select 1 to 7."
                    );
            }
        }

        scanner.close();
    }

    // ======================================
    // DISPLAY MENU
    // ======================================
    private static void displayMenu() {

        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add Full-Time Employee");
        System.out.println("2. Add Contract Employee");
        System.out.println("3. View All Employees");
        System.out.println("4. Search Employee by ID");
        System.out.println("5. Calculate Employee Monthly Pay");
        System.out.println("6. Display Total Employee Count");
        System.out.println("7. Exit");
        System.out.println("===============================");
    }

    // ======================================
    // ADD FULL-TIME EMPLOYEE
    // ======================================
    private static void addFullTimeEmployee() {

        if (!checkAvailableCapacity()) {
            return;
        }

        System.out.println("\n--- Add Full-Time Employee ---");

        try {

            int id = readInt("Enter Employee ID: ");

            if (isDuplicateId(id)) {

                throw new IllegalArgumentException(
                        "Employee ID already exists."
                );
            }

            String name = readString("Enter Employee Name: ");

            String department = readString("Enter Department: ");

            double basicSalary = readDouble(
                    "Enter Basic Salary: "
            );

            double hraPercentage = readDouble(
                    "Enter HRA Percentage: "
            );

            double otherAllowance = readDouble(
                    "Enter Other Allowance: "
            );

            Employee employee = new FullTimeEmployee(
                    id,
                    name,
                    department,
                    basicSalary,
                    hraPercentage,
                    otherAllowance
            );

            employees[employeeCount] = employee;

            employeeCount++;

            System.out.println(
                    "\nFull-Time Employee added successfully!"
            );

        } catch (IllegalArgumentException e) {

            System.out.println("\nError: " + e.getMessage());
        }
    }

    // ======================================
    // ADD CONTRACT EMPLOYEE
    // ======================================
    private static void addContractEmployee() {

        if (!checkAvailableCapacity()) {
            return;
        }

        System.out.println("\n--- Add Contract Employee ---");

        try {

            int id = readInt("Enter Employee ID: ");

            if (isDuplicateId(id)) {

                throw new IllegalArgumentException(
                        "Employee ID already exists."
                );
            }

            String name = readString("Enter Employee Name: ");

            String department = readString("Enter Department: ");

            double dailyRate = readDouble(
                    "Enter Daily Rate: "
            );

            int payableDays = readInt(
                    "Enter Number of Payable Days: "
            );

            Employee employee = new ContractEmployee(
                    id,
                    name,
                    department,
                    dailyRate,
                    payableDays
            );

            employees[employeeCount] = employee;

            employeeCount++;

            System.out.println(
                    "\nContract Employee added successfully!"
            );

        } catch (IllegalArgumentException e) {

            System.out.println("\nError: " + e.getMessage());
        }
    }

    // ======================================
    // VIEW ALL EMPLOYEES
    // ======================================
    private static void viewAllEmployees() {

        if (employeeCount == 0) {

            System.out.println("\nNo employee records available.");

            return;
        }

        System.out.println("\n========== EMPLOYEE RECORDS ==========");

        for (int i = 0; i < employeeCount; i++) {

            employees[i].displayDetails();

            System.out.println("--------------------------------------");
        }
    }

    // ======================================
    // SEARCH EMPLOYEE BY ID
    // ======================================
    private static void searchEmployee() {

        if (employeeCount == 0) {

            System.out.println("\nNo employee records available.");

            return;
        }

        int id = readInt(
                "Enter Employee ID to search: "
        );

        Employee employee = findEmployeeById(id);

        if (employee != null) {

            System.out.println("\nEmployee Found!");

            employee.displayDetails();

        } else {

            System.out.println(
                    "\nEmployee with ID " + id + " not found."
            );
        }
    }

    // ======================================
    // CALCULATE EMPLOYEE PAYROLL
    // ======================================
    private static void calculateEmployeePayroll() {

        if (employeeCount == 0) {

            System.out.println("\nNo employee records available.");

            return;
        }

        int id = readInt(
                "Enter Employee ID to calculate payroll: "
        );

        Employee employee = findEmployeeById(id);

        if (employee != null) {

            System.out.println("\n========== PAYROLL DETAILS ==========");

            employee.displayDetails();

            System.out.printf(
                    "\nFinal Monthly Payable Amount: %.2f%n",
                    employee.calculateMonthlyPay()
            );

        } else {

            System.out.println(
                    "\nEmployee with ID " + id + " not found."
            );
        }
    }

    // ======================================
    // DISPLAY EMPLOYEE COUNT
    // ======================================
    private static void displayEmployeeCount() {

        System.out.println(
                "\nTotal Employees: " + employeeCount
        );
    }

    // ======================================
    // CHECK ARRAY CAPACITY
    // ======================================
    private static boolean checkAvailableCapacity() {

        if (employeeCount >= MAX_EMPLOYEES) {

            System.out.println(
                    "\nEmployee capacity is full. Cannot add more employees."
            );

            return false;
        }

        return true;
    }

    // ======================================
    // CHECK DUPLICATE EMPLOYEE ID
    // ======================================
    private static boolean isDuplicateId(int id) {

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i].getEmployeeId() == id) {

                return true;
            }
        }

        return false;
    }

    // ======================================
    // FIND EMPLOYEE BY ID
    // ======================================
    private static Employee findEmployeeById(int id) {

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i].getEmployeeId() == id) {

                return employees[i];
            }
        }

        return null;
    }

    // ======================================
    // INPUT: INTEGER
    // ======================================
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a valid integer."
                );
            }
        }
    }

    // ======================================
    // INPUT: DOUBLE
    // ======================================
    private static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                return Double.parseDouble(input);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a valid number."
                );
            }
        }
    }

    // ======================================
    // INPUT: STRING
    // ======================================
    private static String readString(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {

                return input;
            }

            System.out.println(
                    "Input cannot be blank. Please try again."
            );
        }
    }
}
