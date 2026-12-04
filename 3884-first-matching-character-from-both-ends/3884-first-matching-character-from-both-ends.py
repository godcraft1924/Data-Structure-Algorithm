class Solution:
    def firstMatchingIndex(self, s: str) -> int:
        left = 0 
        right = len(s) -1 
        res = -1 
        while(left <= right ):
            if s[left] == s[right]:
                res = left 
                break
            left +=  1 
            right -= 1 
        return res
        