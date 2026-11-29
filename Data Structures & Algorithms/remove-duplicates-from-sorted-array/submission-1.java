class Solution {
    public int removeDuplicates(int[] nums) {

        int left =0 , right = left +1;
        int n = nums.length;

        while (right < n) {

            if (nums[left] != nums[right]) {
                nums[left + 1] = nums[right];
                left++;
                right++;
            } else {
                right++;

                if (right > n) {
                    break;
                }
            }
        }

        return left + 1;
        
    }
}