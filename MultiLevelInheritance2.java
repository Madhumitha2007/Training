package InheritanceConcepts;

class Animal1 {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class dog1 extends Animal1 {
    void bark() {
        System.out.println("Dog is barking");
    }
}

class puppy1 extends dog1 {
    void weep() {
        System.out.println("Puppy is weeping");
    }
}

public class MultiLevelInheritance2 {
    public static void main(String[] args) {

        dog1 d = new dog1();
        d.eat();
        d.bark();

        puppy1 p = new puppy1();
        p.bark();
        p.weep();
    }
}