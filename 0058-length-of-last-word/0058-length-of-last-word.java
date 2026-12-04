class Solution {
    public int lengthOfLastWord(String s) {
        String[] fruits = s.split(" ");
        int n = fruits.length; 
        return fruits[n-1].length() ;
        
    }
}