class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] result = new int[2] ;
        int left = 0 ;
        int n = nums.length;  
        int right = n -1 ;
        int low_res  = -1 ;
        while (left<= right ){
            int mid = left + (right - left ) /2 ;
            if(nums[mid] == target ) {
                low_res  =mid ;
                right = mid -  1 ;
            }else if ( nums[mid] > target){
                right = mid  -1 ;
            }else{
                left = mid + 1 ;
            }
        }
        left = 0 ;
        right = n - 1 ;
        int high_result = -1 ;
        while (left <= right ){
            int mid  = left + (right - left )/2 ;
            if (nums[mid] == target ){
                high_result = mid ;
                left = mid + 1;
            } else if (nums[mid] < target ){
                left = mid +1 ; 
            }else{ 
                right = mid  -  1 ;
            }
        }
        result[0] = low_res ; 
        result[1] = high_result ;
        return result ;
    }
}