class Solution {
    public boolean checkAlmostEquivalent(String word1, String word2) {
        /*HashMap<Character,Integer> map1=new HashMap<>();
        HashMap<Character,Integer> map2=new HashMap<>();
        for(int i=0; i<word1.length(); i++){
            char ch=word1.charAt(i);
            map1.put(ch,map1.getOrDefault(ch,0)+1);
        }
         for(int i=0; i<word2.length(); i++){
            char ch=word2.charAt(i);
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }
        for(int i=0; i<word1.length(); i++){
              char ch=word1.charAt(i);
            int freq1=map1.get(ch);
            int freq2=map2.getOrDefault(ch,0);
            if(freq1-freq2<=3){
                return true;
            }
        }
        return false;*/
        int[] freq = new int[26];

        for (char ch : word1.toCharArray()) {
            freq[ch - 'a']++;
        }
        for (char ch : word2.toCharArray()) {
            freq[ch - 'a']--;
        }

        for (int diff : freq) {
            if (Math.abs(diff) > 3) {
                return false;
            }
        }
        return true;
    }
}