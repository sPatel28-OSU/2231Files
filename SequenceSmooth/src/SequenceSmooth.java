import components.sequence.Sequence;

/**
 * Implements method to smooth a {@code Sequence<Integer>}.
 *
 * @author Siddh Patel
 *
 */
public final class SequenceSmooth {

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private SequenceSmooth() {
    }

    /**
     * Smooths a given {@code Sequence<Integer>}.
     *
     * @param s1
     *            the sequence to smooth
     * @param s2
     *            the resulting sequence
     * @replaces s2
     * @requires |s1| >= 1
     * @ensures <pre>
     * |s2| = |s1| - 1  and
     *  for all i, j: integer, a, b: string of integer
     *      where (s1 = a * <i> * <j> * b)
     *    (there exists c, d: string of integer
     *       (|c| = |a|  and
     *        s2 = c * <(i+j)/2> * d))
     * </pre>
     */
    public static void smooth(Sequence<Integer> s1, Sequence<Integer> s2) {
        assert s1 != null : "Violation of: s1 is not null";
        assert s2 != null : "Violation of: s2 is not null";
        assert s1 != s2 : "Violation of: s1 is not s2";
        assert s1.length() >= 1 : "Violation of: |s1| >= 1";

        // TODO - fill in body

        //Non-Recursive Solution
//        if (s1.length() > 1) {
//            s2.clear();
//
//            int maxL = s1.length();
//            int num1 = 0, num2 = 0;
//
//            for (int i = 0; i < maxL - 2; i++) {
//                int avg = 0;
//                num1 = s1.remove(i);
//                num2 = s1.remove(i);
//                avg = (num1 + num2) / 2;
//                s1.add(i, num1);
//                s1.add(i + 1, num2);
//
//                s2.add(i, avg);
//            }
//
//        }

        //Recursive

        s2.clear();
        if (s1.length() > 1) {
            int num1 = s1.remove(0);
            smooth(s1, s2);
            int num2 = s1.remove(0);
            int avg = 0;
            avg = (num1 + num2) / 2;

            s1.add(0, num2);
            s1.add(0, num1);
            s2.add(0, avg);
        }
    }

}
