//How to implementation Runtime Polymorphism(Method Overriding).......

class Animal {
    public void sound() {
        System.out.println("Animal makes a sounf");

    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Bog barks");
    }
}

public class Polymorphism2 {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.sound();
    }

}
