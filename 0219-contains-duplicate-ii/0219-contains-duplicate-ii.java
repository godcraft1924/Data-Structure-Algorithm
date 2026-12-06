class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> dict= new HashMap<>();
        int n = nums.length;
        for(int i = 0 ; i<n ; i++){
            if(dict.containsKey(nums[i])){
                int diff = (dict.get(nums[i]) - i) ;
                if (Math.abs(diff) <= k ){
                    return true;
                }
            }
            dict.put(nums[i],i);
        }
            return false ;
        
    }
}
