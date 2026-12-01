import math
class Solution:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:
        def countUgly(n):
            count = 0 
            ab = math.lcm(a,b)
            ac = math.lcm(a,c)
            bc = math.lcm(b,c )
            abc = math.lcm(a,b,c)
            count += n//a
            count += n//b
            count += n//c
            count += n//abc
            count -= n//ab
            count -= n//ac
            count -= n//bc
            return count



        left = 0 
        right = 2* 10**9 
        res = 2* 10**9
        while (left<=right ):
            mid = left + (right -left ) //2
            if (countUgly(mid) >= n ):
                res = mid 
                right =  mid -1 
            else :
                left= mid +1 
        return res

        