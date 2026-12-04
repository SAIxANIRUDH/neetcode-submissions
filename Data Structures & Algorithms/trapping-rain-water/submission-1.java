class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] leftmax = new int[height.length];
        int[] rightmax = new int[height.length];

        leftmax[0] = height[0];
        for(int i=1;i<height.length;i++){
            leftmax[i] = Math.max(leftmax[i-1],height[i]);
        }
        rightmax[n-1] = height[n-1];
        for(int i=n-2;i>=0;i--){
            rightmax[i] = Math.max(rightmax[i+1],height[i]);
        }

        int water = 0;
        for(int i=0;i<height.length;i++){
            water += Math.min(leftmax[i],rightmax[i]) - height[i];
        }
        return water;
    }
}
