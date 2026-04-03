
public class Fibbo {

    public static void main(String[] args) {
        int ans = findFibbo(4);
        System.out.println(ans);
    }

    static int findFibbo(int n) {
        // base condition
        if (n < 2) {
            return n;   
        }
        return findFibbo(n - 1) + findFibbo(n - 2);
    }
}
