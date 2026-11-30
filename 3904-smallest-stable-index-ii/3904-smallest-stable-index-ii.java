/*class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n=nums.length;
        int[] suffixmin=new int[n];
        suffixmin[n-1]=nums[n-1];
        for(int i=n-2; i>=0; i-- ){
            suffixmin[i]=Math.min(nums[i],suffixmin[i+1]);

        }
        int prefixmax=0;
        for(int i=0; i<n; i++){
            prefixmax=Math.max(prefixmax,nums[i]);
            int score=prefixmax-suffixmin[i];
            if(score<=k){
                return i;
            }
        }
        return -1;
    }
}*/
class Solution {
    public int firstStableIndex(int[] nums, int k) {
     int n=nums.length;
        int[] suffixmin=new int[n];
        int min=Integer.MAX_VALUE;
        for(int i=n-1; i>=0; i--){
            min=Math.min(min,nums[i]);
            suffixmin[i]=min;
        }
        int max=Integer.MIN_VALUE;
        for(int i=0; i<n;i++){
            max=Math.max(max,nums[i]);
            int score=max-suffixmin[i];
            if(score <=k){
            return i;
        }
        }
       
        return -1;
    }
}