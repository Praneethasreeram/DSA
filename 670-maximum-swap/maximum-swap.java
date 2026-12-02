class Solution {
    public int maximumSwap(int num) {
        String s=String.valueOf(num);
        int arr[]=new int[s.length()];
        for(int i=0;i<arr.length;i++)
        {
            char ch=s.charAt(i);
            arr[i]=ch-'0';
           
        }
        int max=0;
        for(int i=0;i<arr.length;i++)
        {
            int left=i;
            int right=-1;
            
            max=arr[i];
            for(int j=i+1;j<arr.length;j++)
            { 
                if(arr[j]>=max)
                {
                  
                    max=arr[j];
                    right=j;
                }
            }
            if(max>arr[i])
            {
                int temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                break;
            }
        }
      
        StringBuilder res=new StringBuilder();
        for(int number : arr)
        {
            res.append(number);
        }
        String finalRes=res.toString();
        return Integer.parseInt(finalRes);

        
    }
}