/**
 * Problem: Demonstrate StackOverflowError by intentionally omitting the base
 * case from recursive factorial. Catch the error only to display a short trace;
 * this is a broken example, not a solution.
 * Time: Recursion never completes normally. Extra space: Grows with each
 * recursive call until the call stack is exhausted.
 */
public class Case09_MissingBaseCase {
    public static long factorialWithoutBaseCase(int n) {
        long smallerFactorial = factorialWithoutBaseCase(n - 1);
        return n * smallerFactorial;
    }

    public static void main(String[] args) {
        System.out.println("Calling factorial(5) without a base case.");
        try {
            long result = factorialWithoutBaseCase(5);
            System.out.println(result);
        } catch (StackOverflowError error) {
            System.err.println(error);
            StackTraceElement[] frames = error.getStackTrace();
            int visibleFrames = Math.min(5, frames.length);

            for (int i = 0; i < visibleFrames; i++) {
                System.err.println("\tat " + frames[i]);
            }
            if (frames.length > visibleFrames) {
                System.err.println("\t... " + (frames.length - visibleFrames) + " more stack frames omitted");
            }
        }
    }
}
