class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> st = new Stack<>();

        int result = 0;

        for (String s : operations) {

            if (s.equalsIgnoreCase("+")) {
                int x = st.pop();
                int y = st.peek();
                int res = x + y;
                st.push(x);
                st.push(res);

            } else if (s.equalsIgnoreCase("D")) {
                int a = st.peek();
                int res = a * 2;
                st.push(res);
            } else if (s.equalsIgnoreCase("C")) {
                st.pop();
            } else {
                int x = Integer.parseInt(s);
                st.push(x);
            }
        }

        while (!st.isEmpty()) {
            result += st.pop();
        }

        return result;

    }
}