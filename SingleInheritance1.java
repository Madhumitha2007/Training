package InheritanceConcepts;

class doctor {
    double salary = 100000;

    void showsalary() {
        System.out.println("Doctor's salary: " + salary);
    }
}

class nurse extends doctor {
    void NurseSalary() {
        double nursesalary = salary / 2;
        System.out.println("Nurse's salary: " + nursesalary);
    }
}

public class SingleInheritance1 {
    public static void main(String[] args) {
        nurse n = new nurse();
        n.showsalary();
        n.NurseSalary();
    }
}