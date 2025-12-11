import components.sequence.Sequence;
import components.sequence.Sequence1L;

/**
 * Implements method to smooth a {@code Sequence<Integer>}.
 *
 * @author Siddh Patel
 *
 */
public final class SequenceSmooth2 {

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private SequenceSmooth2() {
    }

    /**
     * Smooths a given {@code Sequence<Integer>}.
     *
     * @param s1
     *            the sequence to smooth
     * @requires |s1| >= 1
     * @return s2
     * @ensures <pre>
     * |s2| = |s1| - 1  and
     *  for all i, j: integer, a, b: string of integer
     *      where (s1 = a * <i> * <j> * b)
     *    (there exists c, d: string of integer
     *       (|c| = |a|  and
     *        s2 = c * <(i+j)/2> * d))
     * </pre>
     */
    public static Sequence<Integer> smoothest(Sequence<Integer> s1) {
        assert s1 != null : "Violation of: s1 is not null";
        assert s1.length() >= 1 : "Violation of: |s1| >= 1";

        Sequence<Integer> s2 = new Sequence1L<Integer>();

        // TODO - fill in body
        //Non-Recursive Solution
//      if (s1.length() > 1) {
//
//          int maxL = s1.length();
//          int num1 = 0, num2 = 0;
//
//          for (int i = 0; i < maxL - 2; i++) {
//              int avg = 0;
//              num1 = s1.remove(i);
//              num2 = s1.remove(i);
//              avg = (num1 + num2) / 2;
//              s1.add(i, num1);
//              s1.add(i + 1, num2);
//
//              s2.add(i, avg);
//          }
//
//      }

        //Recursive Solution
        if (s1.length() > 1) {
            int num1 = s1.remove(0);
            s2 = smoothest(s1);
            int num2 = s1.remove(0);
            int avg = 0;
            avg = (num1 + num2) / 2;

            s1.add(0, num2);
            s1.add(0, num1);
            s2.add(0, avg);
        }

        return s2;
    }

}
