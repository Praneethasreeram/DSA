class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer,Integer> freq=new HashMap<>();
        int minCount=(nums.length/3)+1;
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            if(!freq.containsKey(nums[i]))
            {
                freq.put(nums[i],1);
            }
            else
            {
                freq.put(nums[i],freq.get(nums[i])+1);
            }
            if(freq.get(nums[i])==minCount)
            {
                res.add(nums[i]);
            }
        }
        return res;
    }
}