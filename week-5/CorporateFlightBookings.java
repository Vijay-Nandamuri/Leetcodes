import java.util.Arrays;

class CorporateFlightBookings {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] diff = new int[n + 1];

        for (int[] b : bookings) {
            int first = b[0] - 1;
            int last = b[1] - 1;
            int seats = b[2];
            diff[first] += seats;
            if (last + 1 < n) {
                diff[last + 1] -= seats;
            }
        }

        int[] answer = new int[n];
        int curr = 0;
        for (int i = 0; i < n; i++) {
            curr += diff[i];
            answer[i] = curr;
        }
        return answer;
    }

    public static void main(String[] args) {
        CorporateFlightBookings obj = new CorporateFlightBookings();
        System.out.println(Arrays.toString(obj.corpFlightBookings(new int[][]{{1, 2, 10}, {2, 3, 20}, {2, 5, 25}}, 5)));
        System.out.println(Arrays.toString(obj.corpFlightBookings(new int[][]{{1, 2, 10}, {2, 2, 15}}, 2)));
    }
}