import components.sequence.Sequence;
import components.sequence.Sequence1L;

/**
 * Put a short phrase describing the program here.
 *
 * @author Put your name here
 *
 */
public final class ProgramSkeleton {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private ProgramSkeleton() {
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        /*
         * Put your main program code here
         *
         *
         */

        Sequence<Integer> x = new Sequence1L<Integer>();

        x.add(0, 1);
        x.add(1, 3);

        System.out.println(x);

        x.add(1, 1);
        System.out.println(x);
    }

}
