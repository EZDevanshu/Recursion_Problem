public class SortedArray {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,2,623,7,8,9};

        boolean ans = isSorted(arr , 0);
        System.out.println(ans);
    }

    static boolean isSorted(int [] arr ,int i){
        if(i == arr.length - 1){
            return true;
        }
        if (arr[i] > arr[i + 1]) {
            return false;
        }
        return isSorted(arr , i + 1);
    }
}
