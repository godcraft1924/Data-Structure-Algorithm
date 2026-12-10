class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>(); 
        int n = nums.length;
        for(int i = 0 ; i<n ;i++){
            map.put(nums[i] , i );
        } 
        for(int i = 0 ; i< operations.length ; i++){
            int oldVal = operations[i][0];
            int newVal = operations[i][1];
            int index = map.get(oldVal) ;
            nums[index] = newVal ; 
            map.remove(oldVal);
            map.put(nums[index] , index );
        }
        return nums ;


    }
}