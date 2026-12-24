class Solution {
    public int candy(int[] ratings) {
        int res = 1, up = 0, down = 0, peak = 0;
        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) {
                peak = ++up;
                down = 0;
                res += 1 + up;
            } else if (ratings[i] == ratings[i - 1]) {
                up = down = peak = 0;
                res += 1;
            } else {
                up = 0;
                down++;
                res += 1 + down + (peak >= down ? -1 : 0);
            }
        }
        return res;
    }
}
