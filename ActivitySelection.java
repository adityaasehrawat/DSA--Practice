/*
 * Question: Activity Selection (Greedy)
 * Given start and finish times of activities, select the maximum number of
 * non-overlapping activities that one person can do. An activity can start
 * at or after the finish time of the previously selected activity.
 *
 * Sample Input:
 * start  = {1, 3, 0, 5, 8, 5}
 * finish = {2, 4, 6, 7, 9, 9}
 *
 * Sample Output:
 * Selected activities: (1, 2) (3, 4) (5, 7) (8, 9)
 * Maximum activities: 4
 */
import java.util.Arrays;

public class ActivitySelection {

    static void selectActivities(int[] start, int[] finish) {
        int n = start.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        // Greedy choice: always consider the activity that finishes earliest.
        Arrays.sort(order, (a, b) -> Integer.compare(finish[a], finish[b]));

        int count = 0;
        int lastFinish = Integer.MIN_VALUE;
        StringBuilder selected = new StringBuilder();

        for (int i : order) {
            if (start[i] >= lastFinish) {
                selected.append("(").append(start[i]).append(", ")
                        .append(finish[i]).append(") ");
                lastFinish = finish[i];
                count++;
            }
        }

        System.out.println("Selected activities: " + selected.toString().trim());
        System.out.println("Maximum activities: " + count);
    }

    public static void main(String[] args) {
        int[] start = {1, 3, 0, 5, 8, 5};
        int[] finish = {2, 4, 6, 7, 9, 9};
        selectActivities(start, finish);
    }
}
