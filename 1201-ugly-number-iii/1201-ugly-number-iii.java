class Solution {    
        static long gcd( long a , long b ){
            while (b!= 0){
                long temp = b ;
                b = a%b ;
                a = temp;
            }
            return a ;
        }

        static long lcm(long a, long b ){
            return (a/gcd(a,b))* b ;  
        }
        
        static long Ugly(long n , long a, long b, long c ){
            long ab = lcm(a,b);
            long ac = lcm(a,c);
            long bc = lcm(b,c);
            long abc = lcm(ab,c );
            long count = 0 ;
            count += n/a;
            count += n/b;
            count += n/c;
            count += n/abc;
            count -= n/ab; 
            count -= n/ac; 
            count -= n/bc;
            return count ;  
        }
    public int nthUglyNumber(int n, int a, int b, int c) {


        long left = 1  ;
        long right = 2_000_000_000L ;
        long  res = 0   ;  
        while (left<=right){
            long mid = left  + (right- left )/2 ;
            if (Ugly(mid,a ,b,c ) >= n ){
                res = mid ;
                right = mid - 1;
            }else {
                left = mid + 1 ;
            }

        }
        return (int) res ;
    }
}