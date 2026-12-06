class Solution:
    def longestConsecutive(self, nums: list[int]) -> int:
        sett= set(nums)
        maxi = 0
        for i in sett: 
            count = 1
            while i-1 not in sett and  i+ count in sett :
                count +=1 
            maxi = max(count,maxi )
        return maxi