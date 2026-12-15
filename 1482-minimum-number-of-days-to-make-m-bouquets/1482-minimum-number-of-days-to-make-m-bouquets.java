class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;

        if((long) m*k > n){
            return -1;
        }

        int min = Integer.MAX_VALUE;

        for(int day : bloomDay){
            min = Math.min(min,day);
        }

        int max = Integer.MIN_VALUE;

        for(int day : bloomDay){
            max = Math.max(max,day);
        }

        int left = min;
        int right = max;
        int minDay = Integer.MAX_VALUE;

        while(left <= right){
            int mid = left + (right - left)/2;
            int bouquet = 0;
            int flowers = 0;

            for(int day : bloomDay){
                if(mid >= day){
                    flowers++;

                    if(flowers == k){
                        bouquet++;
                        flowers = 0;
                    }
                }else{
                    flowers = 0;
                }
            }

            if(bouquet >= m){
                minDay = Math.min(minDay , mid);
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }

        return minDay;
    }
}