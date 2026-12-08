class Solution:
    def minimumAverageDifference(self, nums: list[int]) -> int:
        ans = 0
        res = float("inf")
        total = sum(nums)
        left = 0 
        n = len(nums)        
        for i in range(0,len(nums)):
            left += nums[i]
            left_avg = left//(i+1)
            if i == n-1 :
                right_avg = 0
            else:
                right_avg = (total - left) // (n-i-1)
            diff = abs(left_avg - right_avg )
            if diff <res :
                res = diff 
                ans = i
        return ans
