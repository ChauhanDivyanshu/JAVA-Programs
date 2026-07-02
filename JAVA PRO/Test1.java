class Test1 {
    int a;

    int b;

    Test1(int a, int b) {
        this.a = a;
        this.b = b;

    }

    void display() {
        System.out.println("a = " + a + " b = " + b);
    }

    public static void main(String args[]) {
        Test1 object = new Test1(10 , 20);
        object.display();
    }
}