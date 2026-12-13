class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxPile = Integer.MIN_VALUE;

        for(int pile : piles){
            maxPile = Math.max(maxPile , pile);
        }

        int left = 1;
        int right = maxPile;
        int result = Integer.MAX_VALUE;

        while(left <= right){
            int mid = left + (right - left)/2;
            long hours = 0;

            for(int pile : piles){
                hours += (int)Math.ceil((double) pile / mid);
            }

            if(hours <= h){
                right = mid - 1;
                result = Math.min(result , mid);
            }else{
                left = mid + 1;
            }

        }

        return result;
    }
}