import java.util.Stack;
import java.util.Scanner;

class Solution {

    public static void main(String[] args) {

        Scanner ob = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String s = ob.nextLine();
        System.out.println("The longest valid parentheses is: " + longestValidParentheses(s));
    }

    public static int longestValidParentheses(String s) {

        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {

                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }

        return maxLength;
    }
}