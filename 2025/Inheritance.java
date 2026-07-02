//How to implementation inheritance in java......

class Vehicle {
    public void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {
    public void honk() {
        System.out.println("Car is honking");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.honk();
    }

}
