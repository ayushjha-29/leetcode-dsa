class Solution {
    public char findKthBit(int n, int k) {
        if(n == 1 && k == 1) return '0';

        int mid = (int) Math.pow(2 , n-1);

        if(k < mid){
            return findKthBit(n - 1 , k);
        }else if(k > mid){
            int len = (int) (Math.pow(2 , n-1) - 1.0);
            char bit = findKthBit(n - 1 , 2*len - k + 2);
            return bit == '0' ? '1' : '0';
        }else{
            return '1';
        }
    }
}