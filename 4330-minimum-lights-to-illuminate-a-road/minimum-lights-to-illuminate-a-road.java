class Solution {
    public int minLights(int[] lights) {
        int arr[]=new int[lights.length];
        int count=0;
        int diff[]=new int[lights.length+1];
        for(int i=0;i<lights.length;i++)
        {
            if(lights[i]!=0)
            {
              int left=Math.max(0,i-lights[i]);
              int right=Math.min(lights.length-1,i+lights[i]);
              diff[left]++;
              diff[right+1]--;
             
            }
        }
        int coverage=0;
        for(int i=0;i<lights.length;i++)
        {
            coverage+=diff[i];
            if(coverage>0)
            {
                arr[i]=1;
            }
        }
 for(int i=0;i<lights.length;i++)
 {
            if(arr[i]==0)
            {
           
                    count++;
                    int pos = Math.min(i + 1, lights.length - 1);
                    int left = Math.max(0, pos - 1);
                    int right = Math.min(lights.length - 1, pos + 1);  
                       for(int j=left;j<=right;j++)
                             {
                                 arr[j]=1;
                              }

               
              
            }
 }

        
        return count;
    }
}