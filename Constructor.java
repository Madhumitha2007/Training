
package oopsConcepts;

class StudentDetails {

    int id;
    String name;

    StudentDetails() { // constructor - it is used to initialize an object, automatically assigns initial values when we create an object

        id = 101;
        name = "Madhu";

    }

    void display() {

        System.out.println(id);
        System.out.println(name);

    }

}

public class Constructor {

    public static void main(String[] args) {

        StudentDetails s1 = new StudentDetails();

        s1.display();

    }
}
