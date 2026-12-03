import java.util.*;

public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(0, candidates, target, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int index, int[] candidates, int target, List<Integer> current, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (target < 0 || index == candidates.length) {
            return;
        }
        current.add(candidates[index]);
        backtrack(index, candidates, target - candidates[index], current, result);
        current.remove(current.size() - 1);
        backtrack(index + 1, candidates, target, current, result);
    }

    public static void main(String[] args) {
        CombinationSum sol = new CombinationSum();
        System.out.println(sol.combinationSum(new int[]{2, 3, 6, 7}, 7));
        System.out.println(sol.combinationSum(new int[]{2, 3, 5}, 8));
        System.out.println(sol.combinationSum(new int[]{2}, 1));
    }
}