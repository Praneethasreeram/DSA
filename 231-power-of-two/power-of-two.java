class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n==1)
        {
            return true;
        }
        if(n==0)
        {
            return false;
        }
        while(n!=0)
        {
            int rem=n%2;
            n=n/2;
            if(rem!=0)
            {
                return false;
            }
            if(n==1)
            {
                return true;
            }
        }
        return true;
    }
}