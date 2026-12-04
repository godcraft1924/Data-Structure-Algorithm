class Solution {
    public int firstMatchingIndex(String s) {
        int  n = s.length();
        int left = 0 ;
        int right = n- 1;
        int res = -1; 
        while (left<=right) {
            if (s.charAt(left) == s.charAt(right)){
                res = left ; 
                break ;
            }
            left ++;
            right -- ;
        } 
    return res;
    }
}