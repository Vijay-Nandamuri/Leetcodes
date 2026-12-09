import java.util.Arrays;

class RunningSumOf1dArray {
    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }
        return nums;
    }

    public static void main(String[] args) {
        RunningSumOf1dArray obj = new RunningSumOf1dArray();
        System.out.println(Arrays.toString(obj.runningSum(new int[]{1, 2, 3, 4})));
        System.out.println(Arrays.toString(obj.runningSum(new int[]{1, 1, 1, 1, 1})));
        System.out.println(Arrays.toString(obj.runningSum(new int[]{3, 1, 2, 10, 1})));
    }
}