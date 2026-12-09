class ShiftingLettersII {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] diff = new int[n + 1];

        for (int[] sh : shifts) {
            int start = sh[0];
            int end = sh[1];
            int dir = sh[2] == 1 ? 1 : -1;
            diff[start] += dir;
            if (end + 1 < n) {
                diff[end + 1] -= dir;
            }
        }

        StringBuilder sb = new StringBuilder();
        int curr = 0;
        for (int i = 0; i < n; i++) {
            curr += diff[i];
            int shift = ((curr % 26) + 26) % 26;
            int c = s.charAt(i) - 'a';
            char newChar = (char) ('a' + (c + shift) % 26);
            sb.append(newChar);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        ShiftingLettersII obj = new ShiftingLettersII();
        System.out.println(obj.shiftingLetters("abc", new int[][]{{0, 1, 0}, {1, 2, 1}, {0, 2, 1}}));
        System.out.println(obj.shiftingLetters("dztz", new int[][]{{0, 0, 0}, {1, 1, 1}}));
    }
}