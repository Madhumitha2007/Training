
package oopsConcepts;

class Studentinfo {

    int id;
    String name;
    int marks;

    Studentinfo() {
        id = 101;
        name = "Arun";
        marks = 90;
    }

    Studentinfo(int i, String n) {
        id = i;
        name = n;
    }

    Studentinfo(int i, String n, int m) {
        id = i;
        name = n;
        marks = m;
    }

    void display() {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class ConstructorOverloading {

    public static void main(String[] args) {
    	Studentinfo s1 = new Studentinfo();

        Studentinfo s2 = new Studentinfo(13,"Nishanth");

        Studentinfo s3 = new Studentinfo(25,"Madhumitha");

        Studentinfo s4 = new Studentinfo(10, "Manish", 95);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
