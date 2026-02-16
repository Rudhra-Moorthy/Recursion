package strings;

public class SkipCharacters {

    public static void main(String[] args) {
        String str = "baccad";
        skip("","baapplccad");


    }

    static void skip(String p, String up) {
        if(up.isEmpty()) {
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);
        if(ch == 'a' || ch == 'A') {
            skip(p, up.substring(1));
        }
        else {
            skip(p + ch, up.substring(1));
        }
    }

    static String skipCharacter(String str) {

        if(str.isEmpty())  {
            return "";
        }

        char ch = str.charAt(0);
        if(ch != 'a' && ch != 'A') {
            return ch + skipCharacter(str.substring(1));
        }
        else {
            return skipCharacter(str.substring(1));
        }
    }

    static String skipApple(String str) {
        if(str.isEmpty()) {
            return  "";
        }

        if(str.startsWith("apple")) {
            return skipApple(str.substring(5));
        }
        else {
            return str.charAt(0) + skipApple(str.substring(1));
        }
    }

    static String skipAppNotApple(String str) {
        if(str.isEmpty()) {
            return "";
        }

        if(str.startsWith("app") && !str.startsWith("apple")) {
            return skipAppNotApple(str.substring(3));
        }
        else {
            return str.charAt(0) + skipAppNotApple(str.substring(1));
        }
    }

}
