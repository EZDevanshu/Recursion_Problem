public class SkipString {
    public static void main(String[] args) {
        System.out.println(skipApple("bdapplefgapp"));
    }

    static String skipApple(String p){
        if(p.isEmpty()) return "";

        if(p.startsWith("app") && !p.startsWith("apple")){
            return skipApple(p.substring(3));
        }
        else{
            return p.charAt(0) + skipApple(p.substring(1));
        }
    }

}
