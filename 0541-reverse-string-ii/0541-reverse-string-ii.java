class Solution {
    public String reverseStr(String s, int k) {
        int n = s.length();
        char [] arr = new char[n];

        for(int i=0 ; i<n ; i++){
            arr[i] = s.charAt(i);
        }

        for(int i=0 ; i<n ; i+=(2*k)){

            int left = i;
            int right = Math.min(n - 1 , i + k - 1);

            while(left < right){
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        return new String(arr);

    }
}