class Solution {
    public int maxProduct(int[] nums) {
        int maxEnding=nums[0];
        int minEnding=nums[0];
        int res=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            int tempMax=maxEnding;
            int tempMin=minEnding;
           maxEnding=Math.max(nums[i],Math.max(nums[i]*tempMax,nums[i]*tempMin));
           minEnding=Math.min(nums[i],Math.min(nums[i]*tempMax,nums[i]*tempMin));
           res=Math.max(res,maxEnding);
        }
        return res;
        
    }
}