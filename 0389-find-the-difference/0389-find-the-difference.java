class Solution {
    public char findTheDifference(String s, String t) {
        int[] a = new int[26];
        for(int i = 0 ; i<s.length() ; i++){
            int ch =s.charAt(i);
            int index = (int) ch - 97 ;
            a[index] += 1 ; 
        }
        for(int i = 0 ; i<t.length() ; i++){
            int ch =t.charAt(i);
            int index = (int) ch - 97 ;
            a[index] -= 1 ; 
        }

        for(int i= 0 ; i<26 ; i++ ){
            if (a[i] == -1 ){
                int in = i + 97 ;
                return (char) in; 
            }
        }
        return 'a';
    }
}