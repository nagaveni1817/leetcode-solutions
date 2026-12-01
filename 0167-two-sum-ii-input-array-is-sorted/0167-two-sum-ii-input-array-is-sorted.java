class Solution {
    public int[] twoSum(int[] numbers, int target) {
        /*int left=0;
        int right=numbers.length-1;
        int sum=0;
        while(left<right){
             sum=numbers[left] + numbers[right];
             if(sum==target){
                 return new int[]{left + 1, right + 1};}
            else if(sum>target){
                    right--;
            }
            else
                left++;
                
        }
     return new int[]{0,0} ; */
      HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < numbers.length; i++) {
            int needed = target - numbers[i];

            if (map.containsKey(needed)) {
                return new int[] { map.get(needed)+1, i+1 };
            }

            map.put(numbers[i], i);
        }

        return new int[] {};
    }
   
}