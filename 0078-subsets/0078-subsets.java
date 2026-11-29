/*class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        
    }
}*/
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> cur=new ArrayList<>();
        Arrays.sort(nums);
        findsub(0,nums,cur,res);
        return res;
    }
    static void findsub(int index,int[] arr, List<Integer> cur,List<List<Integer>> res){
        res.add(new ArrayList<>(cur));
        for(int i=index; i<arr.length;i++){
            if(i>index && arr[i]==arr[i-1]){
                continue;
            }
            cur.add(arr[i]);
            findsub(i+1,arr,cur,res);
            cur.remove(cur.size()-1);
            
        }
    }
}