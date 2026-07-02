class Pattern5 {
    public static void printRow(int n) {
        if (n == 0) {
            return;
        }
        System.out.print("1 ");
        printRow(n - 1);
    }

    public static void changeRow(int n) {
        if (n == 0) {
            return;
        }
        changeRow(n - 1);
        printRow(n);
        System.out.print("\n");
    }

    public static void main(String args[]) {
        Pattern5.changeRow(6);
    }
}