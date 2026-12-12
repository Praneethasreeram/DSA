class Solution {
    public int majorityElement(int[] nums) {
     Map<Integer,Integer> map=new HashMap<>();
     for(int i=0;i<nums.length;i++)
     {
        if(!map.containsKey(nums[i]))
        {
            map.put(nums[i],1);
        }
        else
        {
            map.put(nums[i],map.get(nums[i])+1);
        }
     }
     int maxFreq=map.get(nums[0]);
     int max=nums[0];
     for(int i=0;i<nums.length;i++)
     {
        if(map.get(nums[i])>(nums.length)/2)
        {
          if(maxFreq<map.get(nums[i]))
          {
            maxFreq=map.get(nums[i]);
            max=nums[i];
          }
        }
     }
     return max;   
    }
}