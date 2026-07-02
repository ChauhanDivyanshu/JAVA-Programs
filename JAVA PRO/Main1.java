class Calculator {
    double a = 10.05;
    double b = 5.05;

    double Sum() {
        return a + b;
    }

    double Sub() {
        return a - b;
    }

    double Mul() {
        return a * b;
    }

    double Div() {
        return a / b;
    }

}

class Main1 {
    public static void main(String args[]) {
        double sum, sub, mul, div;
        Calculator obj = new Calculator();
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