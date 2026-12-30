class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0 ) return 0;
        int last = Integer.MIN_VALUE;
        int max = 0;
        Set<Integer> hs = new HashSet<>();
        for(int i :nums){
            hs.add(i);
        }
        for(int i:hs){
            if(!hs.contains(i-1)){
                int c = 1;
                int x = i; 
                while(hs.contains(x+1)){
                    c++;
                    x++;
                }
                if(max<c) max = c;
            }
        }
        return max;
    }
}