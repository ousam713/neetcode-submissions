class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        System.out.println(s);
        int n = s.length();
        int i=0,j=n-1;

        while(i<n && j>0){
            while(i<n && !Character.isLetterOrDigit(s.charAt(i))) i++;

            while(j>0 && !Character.isLetterOrDigit(s.charAt(j))) j--;

            if((i<n && j>0) && s.charAt(i) != s.charAt(j)) return false;
            i++;j--;
        }

        return true;
    }
}
