class Solution {
    public int maxArea(int[] heights) {

        int n = heights.length;

        int maxarea = 0;

        int left = 0, right = n-1;

        while (left < right) {

            int h = Math.min(heights[right], heights[left]);

            int area = ((right - left)) * (h);

            maxarea = Math.max(maxarea, area);
            
            if (heights[left] <= heights[right]) {
                left++;
            } else {
                right--;
            }     

        }

        return maxarea;
        
    }
}
