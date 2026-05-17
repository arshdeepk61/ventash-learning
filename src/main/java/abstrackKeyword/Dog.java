package abstrackKeyword;

class Dog extends Animal {
    @Override
    void sound() {

    }
//You cannot create object of abstract class
//Animal a = new Animal(); ❌ ERROR
//Must be inherited using extends
//Child class must implement all abstract methods (otherwise child must also be abstract)
 //   Animal a = new Animal();
//    void sound() {
//        System.out.println("Dog barks");
//    }
}
