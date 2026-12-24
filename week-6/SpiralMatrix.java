import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int m = matrix.length, n = matrix[0].length, r = 0, c = 0, d = 0;
        int[][] dir = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        while (res.size() < m * n) {
            res.add(matrix[r][c]);
            matrix[r][c] = 101; // Mark visited (constraints: -100 <= val <= 100)
            int nr = r + dir[d][0], nc = c + dir[d][1];
            if (nr < 0 || nr >= m || nc < 0 || nc >= n || matrix[nr][nc] == 101) {
                d = (d + 1) % 4; // Turn 90 degrees clockwise
            }
            r += dir[d][0];
            c += dir[d][1];
        }
        return res;
    }
}
