package javafullstack;

//First interface (Parent 1)
interface Father {
 void showFather();
}

//Second interface (Parent 2)
interface Mother {
 void showMother();
}

//Child class implementing both interfaces
class Child implements Father, Mother {

 public void showFather() {
     System.out.println("Father's method");
 }

 public void showMother() {
     System.out.println("Mother's method");
 }

 void display() {
     System.out.println("Child class method");
 }
}

//Main class
public class HybridDemo {
 public static void main(String[] args) {
     Child c = new Child();

     c.showFather();
     c.showMother();
     c.display();
 }
}
