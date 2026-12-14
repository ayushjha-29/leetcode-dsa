class Solution {
    public int shipWithinDays(int[] weights, int days) {
     int maxWeight = Integer.MIN_VALUE;

     for(int weight : weights){
        maxWeight = Math.max(maxWeight , weight);
     }

     int sum = 0;

     for(int weight : weights){
        sum+=weight;
     }

     int left = maxWeight;
     int right = sum;
     int minCapacity = Integer.MAX_VALUE;

     while(left <= right){
        int mid = left + (right - left)/2;
        int daysNeeded = 1;
        int currLoad = 0;

        for(int weight : weights){
            if(weight + currLoad <= mid){
                currLoad+=weight;
            }else{
                daysNeeded++;
                currLoad = weight;
            }
        }

        if(daysNeeded <= days){
            minCapacity = Math.min(minCapacity , mid);
            right = mid - 1;
        }else{
            left = mid + 1;
        }
     }

     return minCapacity;

    }
}