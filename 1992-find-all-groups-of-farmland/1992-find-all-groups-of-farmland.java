class Solution {
    public int[][] findFarmland(int[][] land) {
         List<int[]> result = new ArrayList<>();
        int n = land.length ;
        int m = land[0].length;
        for(int i = 0 ; i<n ; i++ ){
            for(int j = 0 ; j<m; j++){
                if (land[i][j] == 1 ){
                    int r1= i ;
                    int r2 = i ; 
                    int c1 = j ; 
                    int c2 = j ; 
                    while (c2 +1  < m && land[r2][c2+1] == 1 ){
                        c2++ ; 
                    }
                    while (r2+1  < n && land[r2+1][c2]  == 1 ){
                        r2++ ; 
                    }

                    for (int k = r1 ; k <= r2  ;  k++){
                        for (int l = c1 ;  l <= c2 ; l++){
                            land[k][l] = 0 ; 
                        }
                    }

                    result.add(new int[]{r1,c1,r2,c2}) ; 
                }
            }
        }
        return result.toArray(new int[0][]) ;        
    }
}