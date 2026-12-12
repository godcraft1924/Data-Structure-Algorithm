class Solution {
    public long maxProduct(int[] nums) {
        long largest = Long.MIN_VALUE ; 
        long second_largest = Long.MIN_VALUE ;
        for (int x : nums){
            //  find largest and second largest 
            if (Math.abs(x) > largest ){
                second_largest = largest ; 
                largest = Math.abs(x) ; 
            }else if (Math.abs(x)>= second_largest ){
                second_largest= Math.abs(x) ;
            }
        }
        return largest * second_largest * 100000 ; 
        
    }
}