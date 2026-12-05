class Solution {
    public int maxProduct(int[] nums) {
      /*  int left=0;
        int max_prd=Integer.MIN_VALUE;
        int prd=1;
        for(int right=0; right<nums.length; right++){
            prd*=nums[right];
            max_prd=Math.max(max_prd,prd);
            left++;
        }
        return max_prd;*/
        int currentmax=nums[0];
        int currentmin=nums[0];
        int maxprd=nums[0];
        for(int i=1; i<nums.length; i++){
            int tempmax=currentmax;
            int tempmin=currentmin;


            currentmax=Math.max(nums[i],Math.max(tempmax*nums[i],tempmin*nums[i]));
            currentmin=Math.min(nums[i],Math.min(tempmax*nums[i],tempmin*nums[i]));
            maxprd=Math.max(maxprd,currentmax);
        }
        return maxprd;
    }
}