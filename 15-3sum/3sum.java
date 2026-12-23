class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++)
        {
            int fixed=nums[i];
            int l=i+1;
            int r=nums.length-1;
            if(i>0 && nums[i]==nums[i-1])
            {
                continue;
            }
            
            while(l<r)
            {
                
                int currSum=fixed+nums[l]+nums[r];
                if(currSum==0)
                {
                    List<Integer> triplet=new ArrayList<>();
                    triplet.add(fixed);
                    triplet.add(nums[l]);
                    triplet.add(nums[r]); 
                    
                     res.add(triplet);
                    
                    l++;
                    r--;
                 while(l < r && nums[l] == nums[l-1])
                        l++;

                    while(l < r && nums[r] == nums[r+1])
                        r--;
                   
                }
                else if(currSum<0)
                {
                    l++;
                }
                else
                {
                    r--;
                }
            }
            

        }
        return res;
    }
}