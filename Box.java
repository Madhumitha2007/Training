package oopsConcepts;

class Box {

    int length;
    int breadth;
    int height;

    // Constructor 1: No arguments
    Box() {
        length = 1;
        breadth = 1;
        height = 1;
    }

    // Constructor 2: One argument
    Box(int a) {
        length = a;
        breadth = a;
        height = a;
    }

    // Constructor 3: Three arguments
    Box(int l, int b, int h) {
        length = l;
        breadth = b;
        height = h;
    }

    void volume() {
        int v = length * breadth * height;
        System.out.println("Volume: " + v);
    }

    public static void main(String[] args) {

        Box b1 = new Box();
        Box b2 = new Box(5);
        Box b3 = new Box(10, 5, 2);

        b1.volume();
        b2.volume();
        b3.volume();
    }
}