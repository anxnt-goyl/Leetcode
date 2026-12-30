class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] bucket  = new List[nums.length+1];
        HashMap<Integer , Integer> mp = new HashMap<>();
        for(int i =0;i<nums.length;i++){
            mp.put(nums[i] , mp.getOrDefault(nums[i] , 0) + 1);
        }
        for(int i : mp.keySet()) {
            int freq = mp.get(i);
            if(bucket[freq] == null){
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(i);
        }
        int[] res = new int[k];
        int counter = 0;
        for(int i = bucket.length- 1 ; i>=0 && counter < k ; i--){
            if(bucket[i] != null){
                for(int j =0;j<bucket[i].size();j++){
                    res[counter++] = bucket[i].get(j);
                }
            }
        }
        return res;
    }
}