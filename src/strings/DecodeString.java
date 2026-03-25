package strings;

import java.util.Stack;

public class DecodeString {
    public static void main(String[] args) {
        String str = "3[a]2[bc]";
        System.out.println(decode(str));
    }

    private static String decode(String s) {

        Stack<String> stack = new Stack<>();
        for(char ch : s.toCharArray()) {
            if(ch != ']') {
                stack.push(String.valueOf(ch));
            }
            else {
                StringBuilder sb = new StringBuilder();
                while(!stack.isEmpty() && !stack.peek().equals("[")) {
                    sb.insert(0, stack.pop());
                }

                String str = sb.toString();
                sb.setLength(0);
                stack.pop(); // removes "["

                while(!stack.isEmpty() && Character.isDigit(stack.peek().charAt(0))) {
                    sb.insert(0, stack.pop());
                }

                int num = Integer.parseInt(sb.toString());
                for(int i = 1; i <= num; i++) {
                    stack.push(str);
                }
            }
        }

        return String.join("", stack);

    }
}
