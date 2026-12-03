class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int n1 = s1.length(), n2 = s2.length();

        if (n1 > n2) {
            return false;
        }

        //occurence of n1 string 

        int[] a = new int[26];
        int[] b = new int[26];
        int window = n1;

        for (char ch :s1.toCharArray()) {
            a[ch- 'a']++;
        }        

        for (int i=0; i<window; i++) {
            b[s2.charAt(i) - 'a']++;
        }

        if(Arrays.equals(a, b)) 
            return true;
        
        for (int right = window; right<n2; right++) {

            int left = right - window;

            b[s2.charAt(right) - 'a']++;

            b[s2.charAt(left) - 'a']--;

            if (Arrays.equals(a, b))
                return true;
        }

        return false;
    }
}
