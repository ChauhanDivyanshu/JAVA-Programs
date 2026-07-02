abstract class Language {

    public void display() {
        System.out.println("This is java Programming");
    }
}

class Oain extends Language {

    public static void main(String[] args) {
        Oain obj = new Oain();
        obj.display();
    }
}