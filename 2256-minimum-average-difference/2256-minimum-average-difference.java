class Solution {
    public int minimumAverageDifference(int[] nums) {
        int ans = 0 ;
        long left = 0 ;
        int n = nums.length;
        long res = Integer.MAX_VALUE; 
        long total = 0 ;
        for(int num : nums ){
            total += num ;
        }
        for(int i = 0 ; i<n ; i++){
            left += nums[i];
            long left_avg = left/(i+1);
            long right_avg ;
            if (i == n-1 ){
                 right_avg = 0;
            }else{ 
                 right_avg = (total - left ) / (n-i-1);
            }
            long diff = Math.abs(left_avg - right_avg) ;
            if (diff < res ){
                res = diff ;
                ans = i ;
            }
        }
        return ans ;
    }
}