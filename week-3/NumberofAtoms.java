import java.util.*;

class Solution {
    int i;

    public String countOfAtoms(String formula) {
        i = 0;
        TreeMap<String, Integer> map = parse(formula);

        StringBuilder ans = new StringBuilder();

        for (String atom : map.keySet()) {
            ans.append(atom);
            int count = map.get(atom);
            if (count > 1) ans.append(count);
        }

        return ans.toString();
    }

    TreeMap<String, Integer> parse(String s) {
        TreeMap<String, Integer> map = new TreeMap<>();

        while (i < s.length() && s.charAt(i) != ')') {
            if (s.charAt(i) == '(') {
                i++;
                TreeMap<String, Integer> sub = parse(s);
                i++;

                int num = readNum(s);

                for (String atom : sub.keySet())
                    map.put(atom,
                        map.getOrDefault(atom, 0) + sub.get(atom) * num);
            } else {
                int start = i++;

                while (i < s.length() && Character.isLowerCase(s.charAt(i)))
                    i++;

                String atom = s.substring(start, i);
                int num = readNum(s);

                map.put(atom, map.getOrDefault(atom, 0) + num);
            }
        }

        return map;
    }

    int readNum(String s) {
        int num = 0;

        while (i < s.length() && Character.isDigit(s.charAt(i)))
            num = num * 10 + s.charAt(i++) - '0';

        return num == 0 ? 1 : num;
    }
}