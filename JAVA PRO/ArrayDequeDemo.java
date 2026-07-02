import java.util.*;

public class ArrayDequeDemo {
    public static void main(String args[]) {
        Deque<String> dq = new ArrayDeque<String>();

        dq.add("For");
        dq.addFirst("Divyanshu");
        dq.addLast("Chauhan");

        System.out.println(dq);
    }
}