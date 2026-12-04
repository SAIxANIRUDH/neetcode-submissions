class Solution {
    public int maxArea(int[] heights) {
        int maxWater = 0;
        int left = 0;
        int right = heights.length-1;
        while(left < right){
            int area = right - left ;
            int water = area*(Math.min(heights[left],heights[right]));
            maxWater = Math.max(maxWater,water);

            if(heights[left] < heights[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxWater;
    }
}
