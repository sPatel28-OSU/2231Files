import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Put a short phrase describing the program here.
 *
 * @author Put your name here
 *
 */
public final class ProgramWithIOAndStaticMethod {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private ProgramWithIOAndStaticMethod() {
    }

    /**
     * Put a short phrase describing the static method myMethod here.
     *
     * @param nums
     *
     * @param target
     *
     * @return output[]
     */
    public static int[] twoSum(int[] nums, int target) {
        int[] output = new int[2];
        for (int i = 0; i < nums.length; i++) {
            for (int j = 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    output[0] = i;
                    output[1] = j;
                }
            }
        }
        return output;
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();
        /*
         * Put your main program code here; it may call myMethod as shown
         */

        final int size = 4;

        int[] input = new int[size];
        input[0] = 2;
        input[1] = 7;
        input[2] = 11;
        input[3] = 15;

        final int target = 9;

        int[] output = twoSum(input, target);
        for (int i = 0; i < input.length; i++) {
            out.println(input[i]);
        }
        out.println("Output");
        out.println(output[0]);
        out.println(output[1]);

        /*
         * Close input and output streams
         */
        in.close();
        out.close();
    }

}
