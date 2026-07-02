import java.util.*;
import java.util.Collection;
import java.util.List;

public class NewMain {
    public static void main(String[] args) {
        Integer protime[] = { 8, 10 };
        Integer tasktime[] = { 3, 1, 8, 7, 4, 2, 5, 2 };
        ArrayList<Integer> p = new ArrayList<>();
        Collections.addAll(p, protime);
        ArrayList<Integer> t = new ArrayList<>();
        Collections.addAll(t, tasktime);
        System.out.println(processorTime(p, t));

    }

    public static int processorTime(List<Integer> ptime, List<Integer> ttime) {
        int ans[][] = new int[ptime.size()][4];
        Collections.sort(ptime);
        Collections.sort(ttime, Collections.reverseOrder());

        int count = 0;
        int result = Integer.MIN_VALUE;

        for (int i = 0; i < ptime.size(); i++) {
            for (int j = 0; j < 4; j++) {
                ans[i][j] = ptime.get(i) + ttime.get(count);
                count++;
                result = Math.max(result, ans[i][j]);
            }
        }

        return result;
    }
}
