class Student1 {
    int rollno;
    String name;
    double fee;

    Student1(int rollno, String name, double fee) {
        this.rollno = rollno;
        this.name = name;
        this.fee = fee;
    }

    void display() {
        System.out.println(rollno + " " + name + " " + fee);

    }
}

class Test_this2 {
    public static void main(String args[]) {
        Student1 s1 = new Student1(111, "Ankit", 5000);
        Student1 s2 = new Student1(112, "Arzoo", 6000);
        s1.display();
        s2.display();
    }
}