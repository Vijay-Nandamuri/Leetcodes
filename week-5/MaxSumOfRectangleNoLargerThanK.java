import java.util.TreeSet;

class MaxSumOfRectangleNoLargerThanK {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int m = matrix.length;
        int n = matrix[0].length;
        int ans = Integer.MIN_VALUE;

        for (int left = 0; left < n; left++) {
            int[] rowSum = new int[m];
            for (int right = left; right < n; right++) {
                for (int i = 0; i < m; i++) {
                    rowSum[i] += matrix[i][right];
                }

                TreeSet<Integer> set = new TreeSet<>();
                set.add(0);
                int sum = 0;
                for (int s : rowSum) {
                    sum += s;
                    Integer ceil = set.ceiling(sum - k);
                    if (ceil != null) {
                        ans = Math.max(ans, sum - ceil);
                    }
                    set.add(sum);
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        MaxSumOfRectangleNoLargerThanK obj = new MaxSumOfRectangleNoLargerThanK();
        System.out.println(obj.maxSumSubmatrix(new int[][]{{1, 0, 1}, {0, -2, 3}}, 2));
        System.out.println(obj.maxSumSubmatrix(new int[][]{{2, 2, -1}}, 3));
    }
}