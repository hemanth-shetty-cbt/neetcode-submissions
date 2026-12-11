class Solution {
    public int[] dailyTemperatures(int[] temperatures) {


        int n = temperatures.length;

        int[] result = new int[n];
        result[n-1] = 0;
        int count = 0;


        for (int i= n-2; i>=0; i--) {
            count = 0;
            int j = i+1;

            while (j<=n-1) {

                if (temperatures[j] > temperatures[i]) {

                    count = j-i;
                    break;
                }
                j++;
            }
            result[i] = count;
        }

        return result;

        
    }
}
