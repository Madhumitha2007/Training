package oopsConcepts;

class Staff {

    int employeeId;
    String name;
    double salary;

    Staff(int id, String n, double s) {
        employeeId = id;
        name = n;
        salary = s;
    }

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {

        Staff s1 = new Staff(101, "Arun", 25000);

        s1.display();
    }
}