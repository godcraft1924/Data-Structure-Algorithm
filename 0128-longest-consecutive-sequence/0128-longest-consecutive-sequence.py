class Solution:
    def longestConsecutive(self, nums: list[int]) -> int:
        sett= set(nums)
        maxi = 0
        for i in sett: 
            if i -1 in sett :
                continue
            count = 1
            while  i+ count in sett :
                count +=1 
            maxi = max(count,maxi )
        return maxi