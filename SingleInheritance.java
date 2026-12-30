package InheritanceConcepts;
class Animal{//superclass
	//variable(properties)
	//method(behavior)
	void eat() {
		System.out.println("Animal is eating");
	}
	
	
}
class dog extends Animal{//subclasses
	void bark() {
		System.out.println("Dog is barking");
		
	}
}
class puppy extends dog{
	void weep() {
		System.out.println("Puppy is weeping");
	}
}

public class SingleInheritance {
	public static void main(String[] args) {
		dog d = new dog();
		d.eat();
		d.bark();
		puppy p  = new puppy();
		p.bark();
		p.weep();
	}

}
