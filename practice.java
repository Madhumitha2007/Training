package InheritanceConcepts;

class Person {//parent class

    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person constructor called");
    }
}

class Employee extends Person {//single inheritance

    int id;
    double salary;

    Employee(String name, int age, int id, double salary) {
        super(name, age);
        this.id = id;
        this.salary = salary;
    }
}

class Manager extends Employee {//multilevel inheritance

    String department;

    Manager(String name, int age, int id, double salary, String department) {
        super(name, age, id, salary);
        this.department = department;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
    }
}

class Student extends Person {//hierarchical inheritance

    Student(String name, int age) {
        super(name, age);
    }
}

public class practice {

    public static void main(String[] args) {

        Manager m = new Manager("Arun", 25, 101, 50000, "IT");
        m.display();
    }
}