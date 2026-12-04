class Solution {
    public boolean sheCanEat(int[] arr, int h,int mid){
        int cnt = 0;
        for(int i : arr){
            cnt += ( mid + i-1 )/ mid;
        }
        return cnt <=h;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int max = Integer.MIN_VALUE;
        for(int i : piles){
            if(i > max){
                max = i;
            }
        }
        int ans = 0;
        int low = 1;
        int high = max;
        while(low <= high){
            int mid = low + (high - low)/2;

            if(sheCanEat(piles,h,mid)){
                ans = mid;
                high = mid -1;
            }else {
                low = mid + 1;
            }
        }
        return ans;
    }
}
