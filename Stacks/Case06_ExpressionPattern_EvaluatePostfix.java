import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Evaluate a postfix expression (Reverse Polish Notation).
 * Tokens are integers or the operators +, -, * and /. Division truncates
 * toward zero, and valid intermediate results fit in a signed int.
 * Example: ["4", "13", "5", "/", "+"] returns 6.
 */
public class Case06_ExpressionPattern_EvaluatePostfix {
    // Time: O(n). Extra space: O(n), where n is the token count.
    public static int evaluate(String[] tokens) {
        Deque<Integer> operands = new ArrayDeque<>();
        for (String token : tokens) {
            if (!token.equals("+") && !token.equals("-")
                    && !token.equals("*") && !token.equals("/")) {
                operands.push(Integer.parseInt(token));
                continue;
            }
            if (operands.size() < 2) {
                throw new IllegalArgumentException("Missing operands for " + token);
            }
            int right = operands.pop();
            int left = operands.pop();
            switch (token) {
                case "+":
                    operands.push(left + right);
                    break;
                case "-":
                    operands.push(left - right);
                    break;
                case "*":
                    operands.push(left * right);
                    break;
                default:
                    operands.push(left / right);
            }
        }
        if (operands.size() != 1) {
            throw new IllegalArgumentException("Expected one result.");
        }
        return operands.pop();
    }

    public static void main(String[] args) {
        System.out.println(evaluate(new String[] {"4", "13", "5", "/", "+"})); // 6
        System.out.println(evaluate(new String[] {"2", "5", "-"})); // -3
        System.out.println(evaluate(new String[] {"-7", "3", "/"})); // -2
    }
}
