class Solution {
    public int secondHighest(String s) {
        int first  = -1  ; 
        int second   = -1  ; 
        int n = s.length() ; 
        for(int i = 0 ; i < n ; i++ ) {
            char c  = s.charAt(i) ;
            if(Character.isDigit(c)){
                int chr = c -'0' ; 
                if (chr  > first ) {
                    second = first ; 
                    first = chr ; 
                }
                else if (chr < first && chr  > second ) {
                    second = chr ; 
                }
                
            }
        }
        
        return second  ;
    }
}