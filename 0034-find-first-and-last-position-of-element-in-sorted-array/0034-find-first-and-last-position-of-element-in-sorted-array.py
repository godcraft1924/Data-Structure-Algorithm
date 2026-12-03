class Solution:
    def searchRange(self, nums: list[int], target: int) -> list[int]:
        left = 0 
        right = len(nums)-1
        low_result = -1 
        while(left<=right ):
            mid = left + (right - left)//2 
            if nums[mid] == target : 
                low_result = mid 
                right  = mid - 1
            elif (nums[mid] > target):
                right  = mid - 1
            else :
                left = mid +1 
        left = 0 
        right = len(nums)-1  
        high_result = - 1     
        while(left<=right ):
            mid = left + (right - left)//2 
            if nums[mid] == target : 
                high_result = mid 
                left  = mid + 1
            elif (nums[mid] < target) :
                left = mid +1  

            else :
                right = mid - 1 
        return(low_result,high_result)
        