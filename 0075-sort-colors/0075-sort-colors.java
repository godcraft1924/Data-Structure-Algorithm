class Solution {
    public void sortColors(int[] nums) {
        int left= 0 ;
        int n = nums.length ; 
        int right = n-1 ;
        int[] res = {0, 0, 0};
        for (int i = 0 ; i <n ; i++){
            res[nums[i]] += 1 ; 
        }
         System.out.println(Arrays.toString(res));
        int j = 0 ;
        for (int i = 0 ; i <n ; i++){
            System.out.println(res[j] +" "+ j);
            while (res[j] == 0 ){
                j++;
            }
            nums[i] = j ;
            res[j]--;

        }
        
    }
}