public class ReverseNum {
    public static void main(String[] args) {
        int ans = 0;
        int revNum = rev(12345 , ans);
        System.out.println(revNum);
    }

    static int rev(int n , int rem){
        if(n == 0){
            return rem;
        }
        rem = n % 10 + rem * 10;
        return rev(n / 10 , rem);
    }
}
