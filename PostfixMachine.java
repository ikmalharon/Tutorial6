import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine().trim();

        if (!input.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        Stack<Integer> stack = new Stack<>();
        String[] tokens = input.split("\\s+");

        for (String token : tokens) {
            if (token.equals(";")) {
                break;
            }

            if (token.endsWith(";")) {
                token = token.substring(0, token.length() - 1);
            }

            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                int result = 0;

                switch (token) {
                    case "+":
                        result = operand1 + operand2;
                        break;
                    case "-":
                        result = operand1 - operand2;
                        break;
                    case "*":
                        result = operand1 * operand2;
                        break;
                    case "/":
                        result = operand1 / operand2;
                        break;
                }
                stack.push(result);
            } else if (!token.isEmpty()) {
                stack.push(Integer.parseInt(token));
            }
        }

        System.out.println(stack.pop());
    }
}
