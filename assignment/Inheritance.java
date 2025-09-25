package assignment;

class Animal{
	void sound() {
		System.out.println("animal makes a sound ");
	}
}

class Dog extends Animal {
	void sound() {
		System.out.println(" \t bark");
	}
	
}

class cat extends Animal {
	void sound() {
		System.out.println("\t myau");
	}
}

class cow extends Animal {

	void sound() {
		System.out.println(" \t mow");
	}
}
public class Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal myAnimal = new Animal(); 
		Dog mydog = new Dog();
		cat mycat = new cat();
		cow mycow = new cow();
		
		myAnimal.sound();
		mydog.sound();
		mycat.sound();
		mycow.sound();

	}

}
