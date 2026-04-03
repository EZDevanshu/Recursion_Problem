import java.util.ArrayList;
import java.util.SimpleTimeZone;

public class PermutationString {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        findPerm("" , "abc" , list);
        System.out.println(list);
    }

    static void findPerm(String p  , String up , ArrayList<String> list ){
        if(up.isEmpty()) {
            list.add(p);
            return ;
        }
        char ch = up.charAt(0);

        findPerm(p + ch , up.substring(1) , list);

        findPerm(p , up.substring(1) , list);
    }
}
