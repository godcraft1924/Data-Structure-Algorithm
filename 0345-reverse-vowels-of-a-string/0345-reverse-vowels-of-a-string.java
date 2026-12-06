class Solution {
    public String reverseVowels(String s) {
        Stack <Character> stack  =new Stack<>() ; 
        int n = s.length();
        char[] str = new char[n];
        for(int i= 0 ;i<n ;i++){
            if("aeiouAEUIO".indexOf(s.charAt(i)) != -1){
                stack.push(s.charAt(i));
            }
            str[i] = s.charAt(i);
        }
        for(int i = 0 ; i<n ; i ++){
            if ("aeuioAEUIO".indexOf(str[i]) != -1 ){
                char popy = stack.pop();
                str[i] = popy;
            }
        }
        return new String(str);
    }
}