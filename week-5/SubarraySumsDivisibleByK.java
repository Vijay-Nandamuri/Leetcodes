import java.util.HashMap;

class SubarraySumsDivisibleByK {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int n : nums) {
            sum += n;
            int rem = ((sum % k) + k) % k;
            if (map.containsKey(rem)) {
                count += map.get(rem);
            }
            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        SubarraySumsDivisibleByK obj = new SubarraySumsDivisibleByK();
        System.out.println(obj.subarraysDivByK(new int[]{4, 5, 0, -2, -3, 1}, 5));
        System.out.println(obj.subarraysDivByK(new int[]{5}, 9));
    }
}