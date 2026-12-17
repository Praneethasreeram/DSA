class Solution {
    public int maximumSwap(int num) {
        String Snum=Integer.toString(num);
        int[] arrSnum=new int[Snum.length()];
        for(int i=0;i<Snum.length();i++)
        {
            char ch=Snum.charAt(i);
            arrSnum[i]=ch -'0';
        }
        int swaped=0;
        for(int i=0;i<Snum.length();i++)
        {
            int digit=arrSnum[i];
           int max=digit;
           int index=-1;
            for(int j=i+1;j<arrSnum.length;j++)
            {
               if(arrSnum[j]>=max)
               {
                 max=arrSnum[j];
                 index=j;
               }
            }
             if(max>digit)
               {
                int temp=max;
                 arrSnum[index]=arrSnum[i];
                 arrSnum[i]=temp;
                 swaped=1;
               }
            if(swaped==1)
            {
                break;
            }
        }
        String res="";
        for(int i=0;i<arrSnum.length;i++)
        {
            res+=arrSnum[i];
        }
        return Integer.parseInt(res);
    }
}