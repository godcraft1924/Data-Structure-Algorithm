class Solution {
    public int longestValidParentheses(String s) {
        int open = 0 ;
        int close = 0 ; 
        int count = 0 ;
        int n = s.length(); 
        for (int i = 0 ; i<n  ;i ++){
            if (s.charAt(i) == '('){
                open++;
            }else{
                close ++ ;
                if (open == close ){
                    count = Math.max(count, open+ close);}
                else if (close > open ){
                    open  =0 ;
                    close = 0 ;
                }   
            }
        }

        open = 0 ;
        close = 0 ;
        for (int i=0 ; i<n ; i++){
            if (s.charAt(n-i-1) == ')'){
                close ++ ;
            }else {
                open ++ ;
                if (open == close ){
                    count = Math.max(count, open + close) ; 
                } else if (open > close){
                    open = 0 ;
                    close =  0 ;
                }            }
        }

        return count ;
    }
}