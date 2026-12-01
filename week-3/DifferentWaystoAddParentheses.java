import java.util.*;

class Solution {
    Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        if (memo.containsKey(expression))
            return memo.get(expression);

        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < expression.length(); i++) {
            char op = expression.charAt(i);

            if (op == '+' || op == '-' || op == '*') {
                List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                List<Integer> right = diffWaysToCompute(expression.substring(i + 1));

                for (int a : left) {
                    for (int b : right) {
                        if (op == '+') res.add(a + b);
                        else if (op == '-') res.add(a - b);
                        else res.add(a * b);
                    }
                }
            }
        }

        if (res.isEmpty())
            res.add(Integer.parseInt(expression));

        memo.put(expression, res);
        return res;
    }
}