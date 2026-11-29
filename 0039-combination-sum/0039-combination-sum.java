class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res= new ArrayList<>();
        List<Integer> cur=new ArrayList<>();
        findcomb(0,candidates,target,cur,res);
        return res;
    }
    static void findcomb(int index,int[] arr, int target, List<Integer> cur,List<List<Integer>> res){
            if(target==0){
                res.add(new ArrayList<>(cur));
                return;
            }
            if(index==arr.length) return;

            if(arr[index]<=target){
                cur.add(arr[index]);
                findcomb(index,arr,target-arr[index],cur,res);
                cur.remove(cur.size()-1);

            }
            findcomb(index+1,arr,target,cur,res);

        }
}