class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 0;
        HashSet<Integer> hs = new HashSet<>();
        for(int num : nums){
            hs.add(num);
        }
        for(int num : hs){
            if(!hs.contains(num-1)){
                int current = num;
                int length = 1;
            
            while(hs.contains(current+1)){
                current++;
                length++;
            }
            
        longest = Math.max(longest,length);
            }
        }
        return longest;
    }
}
