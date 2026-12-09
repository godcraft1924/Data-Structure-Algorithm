class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character , Set<Character>> map = new HashMap<>();
        for(int i = 0 ; i<mappings.length ; i++){
            char key= mappings[i][0] ; 
            char value = mappings[i][1]; 
            if (!map.containsKey(key)){
                map.put(key , new HashSet<>());
            }
            map.get(key).add(value) ; 
        }
        int m = s.length() ; 
        int n = sub.length();
        for(int i = 0 ; i<= m-n ; i++){
            boolean found  = true ; 
            for(int j = 0; j<n ; j++){
                char c1 = s.charAt(i+j) ;
                char c2  = sub .charAt(j) ; 
                if (c1 != c2 && (!map.containsKey(c2) || !map.get(c2).contains(c1))){
                    found = false ; 
                    break ; 
                }
            }
            if (found){
                return true ; 
            }
        }
        return false; 
    }
}