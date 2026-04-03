import java.util.ArrayList;

public class SearchAll {
    public static void main(String[] args) {
        int arr[] = {1,2,3,2,2,4};
        int target = 2;

        System.out.println(searchAll2(arr , target , 0));

    }

    static ArrayList searchAll(int []arr , int target , int i , ArrayList<Integer> list){
        if(i == arr.length){
            return list;
        }
        if(arr[i] == target){
            list.add(i);
        }
        return searchAll(arr , target , i + 1 , list);
    }

    static ArrayList searchAll2(int []arr , int target , int i){
        ArrayList<Integer> list = new ArrayList<>();
        if(i == arr.length){
            return list;
        }
        if(arr[i] == target){
            list.add(i);
        }
        ArrayList<Integer> haveAll = searchAll2(arr , target , i + 1);

        list.addAll(haveAll);
        return  list;
    }

    // want ans like [1,3,4]
}
