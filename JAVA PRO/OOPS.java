class Pen {
    String color;
    String type;

    public void write() {
        System.out.println("Writing something");
    }

    public void printColor() {
        System.out.println(this.color);
    }
}

class Student {
    String name;
    int age;

    public void printInfo() {
        System.out.println(this.name);
        System.out.println(this.age);

    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;

    }
}

public class OOPS {
    public static void main(String args[]) {
        Student s1 = new Student("Chauhan", 22);
        s1.name = "Chauhan";
        s1.age = 14;

        s1.printInfo();

    }
}