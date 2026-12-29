class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs == null || strs.length == 0) return new ArrayList<>();
        HashMap<String,List<String>> mp = new HashMap<>();
        for(String s : strs){
            char[] k = s.toCharArray();
            Arrays.sort(k);
            String key = String.valueOf(k);
            if(!mp.containsKey(key)){
                mp.put(key,new ArrayList<>());
            }
            mp.get(key).add(s);
        }
        List<List<String>> lst = new ArrayList<>();
        for(Map.Entry<String , List<String>> st : mp.entrySet() ){
            lst.add(st.getValue());
        }
        return lst;
    }
}