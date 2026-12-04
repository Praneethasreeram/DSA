class Solution {
    public int hammingWeight(int n) {
        StringBuilder binary=new StringBuilder();
        int count=0;
        while(n!=0)
        {
            int rem=n%2;
            n=n/2;
            binary.append(rem);
        }
        binary.reverse();
        for(int i=0;i<binary.length();i++)
        {
            if(binary.charAt(i)=='1')
            count++;
        }
        return count;
    }
}