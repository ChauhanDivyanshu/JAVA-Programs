public class Free {
    public static void main(String args[]) {
        String originalStr = "My name is Divyanshu Chauhan And My Father name is Amit Kumar And My Mother name is Aarti Devi";
        String reversedStr = "";

        for (int i = 0; i < originalStr.length(); i++) {
            reversedStr = originalStr.charAt(i) + reversedStr;
        }

        System.out.println("Reversed string: " + reversedStr);
    }
}