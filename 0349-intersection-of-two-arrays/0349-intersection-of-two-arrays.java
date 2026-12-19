class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
      
       int[] nums=new int[nums2.length];
       /* HashMap<Integer,Integer> map=new HashMap<>();
        HashMap<Integer,Integer> map1=new HashMap<>();
        for(int i=0;i<nums1.length;i++){
            map.put(nums1[i],map.getOrDefault(nums1[i],0)+1);
        }
        int k=0;
    
        for(int i=0;i<nums2.length;i++){
         
            if (map.containsKey(nums2[i])){
                map1.put(nums2[i],map1.getOrDefault(nums2[i],0)+1);
                int freq=map1.get(nums2[i]);
                if(freq==1){
                     nums[k]=nums2[i];
                     k++;
                }
               
              

              
            }

        }
         int[] ans=new int[k];
        for(int i=0; i<k;i++){
         ans[i]=nums[i];
                }
        return ans;*/
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums1){
            set.add(num);
        }
        int k=0;
        for(int num:nums2){
            if(set.contains(num)){
                nums[k]=num;
                k++;
                set.remove(num);
            }
        }
        int[] ans=new int[k];
        for(int i=0; i<k;i++){
            ans[i]=nums[i];
        }
        return ans;
    }
}