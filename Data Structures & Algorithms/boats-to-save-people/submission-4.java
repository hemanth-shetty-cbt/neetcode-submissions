class Solution {
    public int numRescueBoats(int[] people, int limit) { 
        
        int n = people.length;
        
        Arrays.sort(people);
        int count = 0;
        int left =0, right = n-1;

        while (left <= right) {

            int sum = people[left] + people[right];

            if (sum > limit) {

                count++;
                right--;
            } else if (sum <= limit) {
                left++;
                count++;
                right--;
            }

        }


        return left == right ? ++count : count;

        
    }
}