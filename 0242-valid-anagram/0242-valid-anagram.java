class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        Map<Character,Integer> hm = new HashMap<Character , Integer>();
        for(int i =0;i<s.length();i++){
            hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
        }
        for(char c : t.toCharArray()){
            if(!hm.containsKey(c)) return false;
            else if(hm.get(c) > 0) hm.put(c, hm.get(c) - 1);
            else return false;
        }
        return true;
        

    }
}