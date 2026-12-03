class Solution {
    public int lengthOfLongestSubstring(String s) {

    int n = s.length();
    int left=0, right=0;

    HashSet<Character> st = new HashSet<>();

    int maxCount = 0;


    while (right < n) {

        //if the character is equal 

        while (st.contains(s.charAt(right))) {
            st.remove(s.charAt(left));
            left++;
        }

        st.add(s.charAt(right));

        maxCount = Math.max(maxCount, right - left +1);
        right++;

    }

    return maxCount;
        
    }
}
