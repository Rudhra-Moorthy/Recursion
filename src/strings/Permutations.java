package strings;

import java.util.ArrayList;
import java.util.List;

public class Permutations {

    public static void main(String[] args) {
        String str = "abc";
        permutation("", str);
        ArrayList<String> ans = permutationList("", str);
        System.out.println(ans);
        System.out.println("Permutation count of " + str + ": " + permutationCount("", str));
    }

    private static int permutationCount(String p, String up) {

        if(up.isEmpty()) {
            return 1;
        }

        int count = 0;
        char ch = up.charAt(0);
        for(int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String s = p.substring(i);
            count += permutationCount(f + ch + s, up.substring(1));
        }

        return count;

    }

    private static void permutation(String p, String up) {

        if(up.isEmpty()) {
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);
        for(int i = 0; i <= p.length(); i++) {
            String first = p.substring(0, i);
            String second = p.substring(i);
            permutation(first + ch + second, up.substring(1));
        }
    }

    private static ArrayList<String> permutationList(String p, String up) {
        if(up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> ans = new ArrayList<>();
        char ch = up.charAt(0);

        for(int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String s = p.substring(i);
            ans.addAll(permutationList(f + ch + s, up.substring(1)));
        }

        return ans;
    }

    private static void permutationList(String p, String up, List<String> list) {
        if(up.isEmpty()) {
            list.add(p);
            return;
        }
        char ch = up.charAt(0);
        for(int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String s = p.substring(i);
            permutationList(f + ch + s, up.substring(1), list);
        }
    }

}
