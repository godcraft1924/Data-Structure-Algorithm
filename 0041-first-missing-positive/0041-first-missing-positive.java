class Solution {
    public int firstMissingPositive(int[] nums) {
     boolean isOne = false ; 
     int  n = nums.length;
     for(int i = 0 ;  i<n ; i++){
        if (nums[i] == 1  ){
            isOne = true ; 
        }if(nums[i] <= 0  || nums[i] > n ){
            nums[i] = 1 ;
        } 
     }   
    if(!isOne){
        return 1 ; 
    }
    for(int i = 0 ;  i<n ; i++){
        int number = Math.abs(nums[i]) ;
        int index = number -1 ;
        if (nums[index] > 0 ){
        nums[index] = nums[index] * -1 ;
        }
    }
    //  System.out.println(Arrays.toString(nums)); 
    for(int i = 1 ;  i<n ; i++){
        if(nums[i] > 0 ){
            return i+1 ;
        }
    }
    return n +1  ; 


    }
}