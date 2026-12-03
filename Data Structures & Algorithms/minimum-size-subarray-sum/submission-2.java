class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int left = 0;
        int n = nums.length;

        int sum = 0, len = Integer.MAX_VALUE;

        for (int right=0; right<n; right++) {

            sum = sum + nums[right];

            while (sum >=target) {

                int l = right -left +1;
                len = Math.min(len, l);
                sum = sum - nums[left];
                left++;
            }
            
        }

        return len == Integer.MAX_VALUE ? 0 : len;
        
    }
}