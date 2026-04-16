package oopsconcept;

//Single Inheritance
class Parent{
	void display() {
		System.out.println("Displaying parent class");
	}
}
 
class Child extends Parent{
	void disp() {
		System.out.println("Displaying child class");
	}
}

//multi level inheritance

class GrandParent{
	void gp() {
		System.out.println("grand parent class");
	}
}

class ParentClass extends GrandParent{
	void p() {
		System.out.println("parent class");
	}
}

class ChildClass extends ParentClass{
	void c() {
		System.out.println("child class");
	}
}

//Hierarchical Inheritance

class Fruits{
	void sweet() {
		System.out.println("The fruits are very sweet");
	}
}

class Apple extends Fruits{
	void sweetApple() {
		System.out.println("The Apples are very sweet");
	}
}

class Banana extends Fruits{
	void sweetBanana() {
		System.out.println("The Banana are very sweet");
	}
}

//multiple inheritance

interface ParentOne{
	
}

interface ParentTwo{
	
}

class ChildOne implements ParentOne,ParentTwo {
	
}


public class InheritanceDemo {

	public static void main(String[] args) {
		

		Child c = new Child();
		c.disp();
		c.display();
		
		ChildClass cc = new ChildClass();
		cc.c();
		cc.gp();
		cc.p();
		
		Banana b = new Banana();
		b.sweet();
		b.sweetBanana();
		
		Apple a = new Apple();
		a.sweet();
		a.sweetApple();
		
	}

}
