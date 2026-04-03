import java.util.ArrayList;
import java.util.List;

public class SubSet {
    public static void main(String[] args) {
        int arr [] = {1, 2, 2};

        System.out.println(subsetDuplicate(arr));
    }

    static List<List<Integer>> subset(int []arr){
        List<List<Integer>> outer = new ArrayList<>();

        outer.add(new ArrayList<>());

        for (int num : arr){
            int n = outer.size();
            for(int i = 0 ; i < n ; i++){
                List<Integer> inner = new ArrayList<>(outer.get(i));
                inner.add(num);
                outer.add(inner);
            }
        }
        return outer;
    }

    static List<List<Integer>> subsetDuplicate(int []arr){
        List<List<Integer>> outer = new ArrayList<>();

        outer.add(new ArrayList<>());
        int start = 0;
        int end = 0;

        for (int  j  = 0 ; j < arr.length ; j++){
            start = 0;
            if(j > 0 && arr[j] == arr[j - 1]){
                start = end + 1;
            }
            end = outer.size() - 1;
            int n = outer.size();
            for(int i = start ; i < n ; i++){
                List<Integer> inner = new ArrayList<>(outer.get(i));
                inner.add(arr[j]);
                outer.add(inner);
            }
        }
        return outer;
    }
}
