class Solution {
    public List<Integer> majorityElement(int[] nums) {
         ArrayList<Integer> arr = new ArrayList<>();
        HashMap<Integer,Integer> hm = new HashMap<>();
        int k = Math.floorDiv(nums.length,3);
        for(int i : nums){
            if(!arr.contains(i)){
                hm.put(i , hm.getOrDefault(i , 0)+1);
                if(hm.get(i) > k) arr.add(i);
            }
        }
        return arr;
    }
}