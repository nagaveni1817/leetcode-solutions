class Solution {
    public int thirdMax(int[] nums) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        HashSet<Integer> set=new HashSet<>();
        for(int i=0; i<nums.length; i++){
            if(set.add(nums[i])){
                pq.offer(nums[i]);
                if(pq.size()>3){
                    pq.poll();
                }
            }
        } 
        return pq.size()==3? pq.peek():Collections.max(set);
    }
}