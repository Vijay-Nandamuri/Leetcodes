class CarPooling {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] diff = new int[1001];

        for (int[] t : trips) {
            int passengers = t[0];
            int from = t[1];
            int to = t[2];
            diff[from] += passengers;
            diff[to] -= passengers;
        }

        int curr = 0;
        for (int i = 0; i < 1001; i++) {
            curr += diff[i];
            if (curr > capacity) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        CarPooling obj = new CarPooling();
        System.out.println(obj.carPooling(new int[][]{{2, 1, 5}, {3, 3, 7}}, 4));
        System.out.println(obj.carPooling(new int[][]{{2, 1, 5}, {3, 3, 7}}, 5));
    }
}