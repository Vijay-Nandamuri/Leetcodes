import java.util.*;

public class LetterCombination {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits.length() == 0) {
            return result;
        }
        String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        backtrack(0, digits, map, new StringBuilder(), result);
        return result;
    }

    private void backtrack(int index, String digits, String[] map, StringBuilder current, List<String> result) {
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }
        String letters = map[digits.charAt(index) - '0'];
        for (int i = 0; i < letters.length(); i++) {
            current.append(letters.charAt(i));
            backtrack(index + 1, digits, map, current, result);
            current.deleteCharAt(current.length() - 1);
        }
    }

    public static void main(String[] args) {
        LetterCombination sol = new LetterCombination();
        System.out.println(sol.letterCombinations("23"));
        System.out.println(sol.letterCombinations("2"));
        System.out.println(sol.letterCombinations(""));
    }
}