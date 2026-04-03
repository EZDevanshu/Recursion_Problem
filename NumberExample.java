// lecture No : 23 : kunal kushwaha Recurtion

// Q1 : write a function that takes in a number and print it 
// print first 5 Numbers : 1 2 3 4 5

public class NumberExample {

    public static void main(String[] args) {
        print1(1);
    }

    static void print1(int n) {
        System.out.println(n);
        priint2(2);
    }

    static void priint2(int n) {
        System.out.println(n);
        priint3(3);
    }

    static void priint3(int n) {
        System.out.println(n);
        priint4(4);
    }

    static void priint4(int n) {
        System.out.println(n);
        priint5(5);
    }

    static void priint5(int n) {
        System.out.println(n);
    }
}
