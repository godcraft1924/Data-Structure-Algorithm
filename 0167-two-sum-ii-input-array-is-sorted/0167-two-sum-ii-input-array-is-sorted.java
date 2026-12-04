class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0 ;
        int n = numbers.length ; 
        int right = n-1 ;
        int[] a = new int[2];
        while(left<right ){
            int ans = numbers[left]+ numbers[right] ;
            if (ans == target){
                a[0] = left+ 1;
                a[1] = right +1 ;
                break  ;
            }else if(ans > target) {
                right -- ;
            }else{
                left ++;

            }
        }        
        return a ;
    }
}