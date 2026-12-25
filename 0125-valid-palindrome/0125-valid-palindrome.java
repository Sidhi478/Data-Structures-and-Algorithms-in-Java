class Solution {
    public boolean isPalindrome(String s) {

        s = s.toLowerCase();
        s = s.replaceAll("[^a-zA-Z0-9]", "");

        int n = s.length();

        for(int i = 0; i < n/2; i++) {

            for(int j = n-1-i; j >= n-1-i; j--) {

                if(s.charAt(i) != s.charAt(j)) {
                    return false;
                }
            }
        }

        return true;
    }
}