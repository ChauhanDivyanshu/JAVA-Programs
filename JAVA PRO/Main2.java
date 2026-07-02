class Main2 {
    public static void main(String args[]) {
        double sum, sub, mul, div;
        Calculator1 obj = new Calculator1();
        sum = obj.Sum();
        sub = obj.Sub();
        mul = obj.Mul();
        div = obj.Div();

        System.out.println(sum);
        System.out.println(sub);
        System.out.println(mul);
        System.out.println(div);

    }
}