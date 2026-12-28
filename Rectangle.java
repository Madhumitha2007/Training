package oopsConcepts;

class Rectangle {

    int length;
    int breadth;

    void area() {
        int a = length * breadth;
        System.out.println("Area: " + a);
    }

    void perimeter() {
        int p = 2 * (length + breadth);
        System.out.println("Perimeter: " + p);
    }

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();

        r1.length = 10;
        r1.breadth = 5;

        r1.area();
        r1.perimeter();
    }
}