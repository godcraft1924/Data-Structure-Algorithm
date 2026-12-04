class Solution {
    public int searchInsert(int[] nums, int target) {
        int low = 0 ;
        int n = nums.length ; 
        int high = n-1 ;
        int res  = -1 ;
        while(low<= high ){
            int mid = low +(high - low )/2  ;
            if (nums[mid] == target ){
                return mid ;
            }else if (nums[mid] < target ){
                res = mid ;
                low = mid +1 ;
            }else{
                high = mid -1 ;
                
            }
        }
        // System.out.print(low);
        // System.out.print(high);
        return res +1  ;
        }
      
}