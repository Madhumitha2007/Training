package oopsConcepts;

class Employee {

    int employeeId;
    String employeeName;
    double salary;

    public static void main(String[] args) {

        Employee e1 = new Employee();
        Employee e2 = new Employee();

        e1.employeeId = 101;
        e1.employeeName = "Nishanth";
        e1.salary = 25000;

        e2.employeeId = 102;
        e2.employeeName = "Madhumitha";
        e2.salary = 30000;

        System.out.println("Employee 1 Details");
        System.out.println("ID: " + e1.employeeId);
        System.out.println("Name: " + e1.employeeName);
        System.out.println("Salary: " + e1.salary);

        System.out.println("Employee 2 Details");
        System.out.println("ID: " + e2.employeeId);
        System.out.println("Name: " + e2.employeeName);
        System.out.println("Salary: " + e2.salary);
    }
}