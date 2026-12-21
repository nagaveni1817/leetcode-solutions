class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        HashMap<Integer,Integer> map1=new HashMap<>();
       
        for(int num:arr1){
            map1.put(num,map1.getOrDefault(num,0)+1);
        }
       
        int n=arr1.length;
        int[] res=new int[n];

        ArrayList<Integer> list=new ArrayList<>();
        for(int num:map1.keySet()){
            list.add(num);
        }
        Collections.sort(list);
        int i=0;
         for (int num : arr2) {
            int freq = map1.get(num);

            while (freq > 0) {
                res[i] = num;
                i++;
                freq--;
            }

            map1.remove(num);
        }
        for(int num:list){
            int freq=map1.getOrDefault(num,0);
            while(freq>0){
                res[i]=num;
                i++;
                freq--;
             }
       
        }
        return res;
    }
}