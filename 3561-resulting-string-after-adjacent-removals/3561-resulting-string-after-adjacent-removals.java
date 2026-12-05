class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new  Stack<>();
        for(int i = 0 ; i< s.length() ; i ++){
            int n = stack.size();
            char p = s.charAt(i);
            if (n != 0 && Math.abs((int)p  - (int)stack.peek())% 24 == 1 ){
                stack.pop();
            }else{
                stack.push(s.charAt(i)) ;
            }

        }
        StringBuilder sb = new StringBuilder();

        for (char c : stack) {
            sb.append(c);
        }

        return sb.toString();
    }
}