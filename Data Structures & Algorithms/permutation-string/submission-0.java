class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int left = 0;
        int[] freqs1 = new int[26];
        int[] freqs2 = new int[26];
        for(int i =0;i<s1.length();i++){
            freqs1[s1.charAt(i)-'a']++;
        }
        for(int right = 0;right < s2.length();right++){

            while(right - left + 1 > s1.length()){
                freqs2[s2.charAt(left)-'a']--;
                left++;
            }
            freqs2[s2.charAt(right)-'a']++;

            if(Arrays.equals(freqs1,freqs2)){
                return true;
            }
            
        }
        return false;
    }
}
