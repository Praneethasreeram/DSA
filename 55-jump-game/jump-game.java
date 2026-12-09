class Solution {
    public boolean canJump(int[] nums) {
        int maxPos=0;
        
        for(int i=0;i<nums.length-1;i++)
        {
             if(maxPos<i)
           {
             return false;
           }
           int pos=nums[i]+i;
           maxPos=Math.max(maxPos,pos);
          
        }
        if(maxPos>=nums.length-1)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}