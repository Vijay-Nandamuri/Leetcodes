import java.util.*;

class Solution {
    public boolean canReach(int[] arr, int start) {
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);

        while (!q.isEmpty()) {
            int i = q.poll();

            if (arr[i] == 0) return true;
            if (arr[i] < 0) continue;

            int jump = arr[i];
            arr[i] = -arr[i];

            if (i + jump < arr.length)
                q.offer(i + jump);

            if (i - jump >= 0)
                q.offer(i - jump);
        }

        return false;
    }
}