class Solution {
    public int maxProduct(int[] nums) {
        int product=1;
        int maxProduct=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            product=nums[i];
            maxProduct=Math.max(product,maxProduct);
            for(int j=i+1;j<nums.length;j++)
            {
                product=product*nums[j];
                maxProduct=Math.max(product,maxProduct);
            }
        }
        return maxProduct;
        
    }
}