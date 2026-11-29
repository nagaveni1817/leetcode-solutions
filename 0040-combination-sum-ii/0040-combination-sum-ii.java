class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
         List<List<Integer>> res= new ArrayList<>();
        List<Integer> cur=new ArrayList<>();
        Arrays.sort(candidates);
        findcomb(0,candidates,target,cur,res);
        return res;
    }
    static void findcomb(int index,int[] arr, int target, List<Integer> cur,List<List<Integer>> res){
        if(target==0){
            res.add(new ArrayList<>(cur));
            return;
        }
        for(int i=index; i<arr.length; i++){
            if(i>index && arr[i]==arr[i-1]){
                continue;
            }
            if(arr[i]>target){
                break;
            }
            cur.add(arr[i]);
            findcomb(i+1,arr,target-arr[i],cur,res);
            cur.remove(cur.size()-1);
        }
    }          
}