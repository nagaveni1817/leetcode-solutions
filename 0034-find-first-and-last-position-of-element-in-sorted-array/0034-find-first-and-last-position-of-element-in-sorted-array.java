class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left=0;
        int right=nums.length-1;
        int f=-1;
        int l=-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(target == nums[mid]){
                f=mid;
               right=mid-1;
            }
            else if(target > nums[mid]){
                left=mid+1;
            }
            else if(target < nums[mid]){
                right=mid-1;
            }
        }
        left=0;
        right=nums.length-1;
         while(left<=right){
            int mid=left+(right-left)/2;
            if(target == nums[mid]){
                l=mid;
               left=mid+1;
            }
            else if(target > nums[mid]){
                left=mid+1;
            }
            else if(target < nums[mid]){
                right=mid-1;
            }
            
        
        }
       return new int[]{f,l};
     
    }
}