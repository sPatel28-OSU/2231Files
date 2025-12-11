import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.stack.Stack;

/**
 * Simple HelloWorld program (clear of Checkstyle and SpotBugs warnings).
 *
 * @author P. Bucci
 */
public final class HelloWorld {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private HelloWorld() {
        // no code needed here
    }

    /**
     * Shifts entries between {@code leftStack} and {@code rightStack}, keeping
     * reverse of the former concatenated with the latter fixed, and resulting
     * in length of the former equal to {@code newLeftLength}.
     *
     * @param <T>
     *            type of {@code Stack} entries
     * @param leftStack
     *            the left {@code Stack}
     * @param rightStack
     *            the right {@code Stack}
     * @param newLeftLength
     *            desired new length of {@code leftStack}
     * @updates leftStack, rightStack
     * @requires <pre>
     * 0 <= newLeftLength  and
     * newLeftLength <= |leftStack| + |rightStack|
     * </pre>
     * @ensures <pre>
     * rev(leftStack) * rightStack = rev(#leftStack) * #rightStack  and
     * |leftStack| = newLeftLength}
     * </pre>
     */
    private static <T> void setLengthOfLeftStack(Stack<T> leftStack, Stack<T> rightStack,
            int newLeftLength) {

        while (leftStack.length() != newLeftLength) {
            if (newLeftLength < leftStack.length()) {
                T x = leftStack.pop();
                rightStack.push(x);
            } else if (newLeftLength > leftStack.length()) {
                T x = rightStack.pop();
                leftStack.push(x);
            }
        }

    }

    /**
     * Returns the integer average of two given {@code int}s.
     *
     * @param j
     *            the first of two integers to average
     * @param k
     *            the second of two integers to average
     * @return the integer average of j and k
     * @ensures average = (j+k)/2
     */
    public static int average(int j, int k) {

        int num1 = j / 2;
        int num2 = k / 2;
        int rem1 = j % 2;
        int rem2 = k % 2;
        int ans = num1 + num2;

        if (rem1 == 1 && rem2 == 1) {
            ans += 1;
        } else if (rem1 == -1 && rem2 == -1) {
            ans -= 1;
        }

        return ans;

    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments; unused here
     */
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();
        String s = "101";
        out.println(s);
        String q = s.substring(0, 1);
        out.println(q);
        s = s.substring(0, s.length() - 1);
        out.println(s);
        int k = Integer.parseInt(q);
        out.println(k);

    }

}
