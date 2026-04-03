public class LinearSearch {
    public static void main(String[] args) {
        int [] arr = {1,2,4,5,6,7,8,9};
        int target = 9;

        int indexAns = search(arr , target , 0);
        System.out.println(indexAns);
    }

    static int search(int []arr , int target, int i){
        if(i == arr.length - 1 && !(arr[i] == target)){
            return -1;
        }
        if(arr[i] == target){
            return i;
        }
        return  search(arr , target , i + 1);

    }
}
