class Test_this {
    void m() {
        System.out.println(this);
    }

    public static void main(String arg[]) {
        Test_this obj = new Test_this();
        System.out.println(obj);
        obj.m();
    }
}