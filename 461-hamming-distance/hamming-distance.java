class Solution {
    public int hammingDistance(int x, int y) {
        String Sx=Integer.toBinaryString(x);
        String Sy=Integer.toBinaryString(y);
       
        int count=0;
        int max=Math.max(Sx.length(),Sy.length());
        Sx=String.format("%"+max+"s",Sx).replace(' ','0');
        Sy=String.format("%"+max+"s",Sy).replace(' ','0');
         int indexX=Sx.length()-1;
        int indexY=Sy.length()-1;
        while(indexX>=0 && indexY>=0)
        {
            if(Sx.charAt(indexX)!=Sy.charAt(indexY))
            {
                count++;
            }
            indexX--;
            indexY--;
        }
        return count;
    }
}