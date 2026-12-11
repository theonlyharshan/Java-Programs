import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        int max = 0;
        int start = 0;

        for (int i = 0; i < str.length(); i++) {
            HashSet<Character> set = new HashSet<>();

            for (int j = i; j < str.length(); j++) {
                char ch = str.charAt(j);

                if (set.contains(ch)) {
                    break;
                }

                set.add(ch);

                if (set.size() > max) {
                    max = set.size();
                    start = i;
                }
            }
        }

        System.out.println(str.substring(start, start + max));
        System.out.println(max);
    }
}