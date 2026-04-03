public class CountZero {
    public static void main(String[] args) {
        int n = 270307;
        int count = 0;

        int ans = zero(n , count);
        System.out.println(ans);
    }

    static int zero(int n , int countZero){
        if(n == 0){
            return countZero;
        }
        int digit = n % 10;
        n /= 10;

        if(digit == 0){
            return zero(n , countZero + 1);
        }
        return  zero(n , countZero);
    }
}
