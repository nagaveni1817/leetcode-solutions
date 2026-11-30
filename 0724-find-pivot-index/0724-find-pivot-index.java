class Solution {
    public int pivotIndex(int[] nums) {
       /* int total=0;
        for(int num:nums){
            total+=num;
        }
        int left=0;
        for(int i=0;i<nums.length;i++){
            int right=total-left-nums[i];
            if(left==right){
                return i;
            }
            left+=nums[i];
        }
    return -1;*/
    int n=nums.length;
    int[] prefix=new int[n];
    int[] suffix=new int[n];
    prefix[0]=nums[0];
    suffix[n-1]=nums[n-1];
    for(int i=1; i< n;i++){
        prefix[i]=prefix[i-1]+nums[i];
    }
    for(int i=n-2;i>=0;i--){
        suffix[i]=suffix[i+1]+nums[i];
    }
    for(int i=0; i< n;i++){
        if(prefix[i]==suffix[i]) return i;
    }
    return -1;
    }
   
}