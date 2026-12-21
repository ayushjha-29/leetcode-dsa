class Solution {
    public double myPow(double x, int n) {
        long pow = n;

        boolean negative = n < 0;

        if(negative){
            pow = -pow;
        }

        double result = calculate(x , pow);

        if(negative){
            return 1/result;
        }

        return result;
    }

    public double calculate(double x , long n){
        if(n == 0) return 1;

        double half = calculate(x , n/2);

        if(n % 2 == 0){
            return half * half;
        }else{
            return half * half * x;
        }
    }
}