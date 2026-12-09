import java.util.HashMap;

class ContiguousArray {
    public int findMaxLength(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        int sum = 0;
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += (nums[i] == 0 ? -1 : 1);
            if (map.containsKey(sum)) {
                maxLen = Math.max(maxLen, i - map.get(sum));
            } else {
                map.put(sum, i);
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {
        ContiguousArray obj = new ContiguousArray();
        System.out.println(obj.findMaxLength(new int[]{0, 1}));
        System.out.println(obj.findMaxLength(new int[]{0, 1, 0}));
        System.out.println(obj.findMaxLength(new int[]{0, 1, 1, 1, 1, 1, 0, 0, 0}));
    }
}