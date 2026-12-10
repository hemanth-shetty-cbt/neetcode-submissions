class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> st = new Stack<>();
        int n = asteroids.length;

        for (int i=0; i<n; i++) {


           while (!st.isEmpty() && asteroids[i] < 0 && st.peek() > 0) {

            int top = st.peek();

            int diff = asteroids[i] + top;

            if (diff == 0) {
                asteroids[i] = 0;
                st.pop();
            } else if (diff > 0 ) {
                asteroids[i] = 0;
            } else {
                st.pop();
            }

           }

           if (asteroids[i] != 0) {
            st.push(asteroids[i]);
           }
        }

        int size = st.size();

        int[] result = new int[size];

        for (int i = size-1; i>=0; i--) {
            result[i] = st.get(i);
        }

        return result;
    }
}