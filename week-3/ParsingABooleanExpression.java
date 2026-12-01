class Solution {
    public boolean parseBoolExpr(String s) {
        Stack<Character> st = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == ')') {
                int t = 0, f = 0;

                while (st.peek() != '(') {
                    char x = st.pop();
                    if (x == 't') t++;
                    if (x == 'f') f++;
                }

                st.pop();
                char op = st.pop();

                if (op == '!') {
                    st.push(t == 1 ? 'f' : 't');
                } else if (op == '&') {
                    st.push(f == 0 ? 't' : 'f');
                } else {
                    st.push(t > 0 ? 't' : 'f');
                }
            } else if (c != ',') {
                st.push(c);
            }
        }

        return st.peek() == 't';
    }
}