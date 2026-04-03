
public class Permutation {

    public static void main(String[] args) {
        permutations("", "abc");
    }

    static void permutations(String p, String up) {

        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        for (int i = 0; i <= p.length(); i++) {
            String front_part = p.substring(0, i);
            String reamin_part = p.substring(i, p.length());
            permutations(front_part + ch + reamin_part, up.substring(1));
        }
    }
}
