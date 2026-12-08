class Solution {
    public int removeDuplicates(int[] nums) {
         int k=2;
        if(nums.length<3)
        {
            return k;
        }
        if(nums.length==3)
        {
           if(nums[k]==nums[k-2])
           {
              return 2;
           }
           else
           {
            return 3;
           }
        }
        if(nums.length>3)
        {
           for(int i=2;i<nums.length;i++)
        {
            if(nums[k-2]!=nums[i])
            {
                nums[k]=nums[i];
                k++;
            }
        }
        
        }
        return k;
        
    }
}