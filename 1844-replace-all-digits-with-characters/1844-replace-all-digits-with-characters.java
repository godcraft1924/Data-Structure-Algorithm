class Solution {
    public String replaceDigits(String s) {
        char[] charArray = s.toCharArray();
        int n = charArray.length ; 
        for(int i = 1 ; i <n ; i+= 2  ){
            int before = (int) charArray[i-1]; 
            int current = charArray[i] - '0';
            int sum = before +current ;
            charArray[i] = (char) sum ; 
        }
    return new String(charArray);
    }
}