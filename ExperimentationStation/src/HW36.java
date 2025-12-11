import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Homework number 35.
 */
public class HW36 {

    /**
     *
     * @param args
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        out.print("Enter a file path to read from: ");
        String file = in.nextLine();

        out.print("Enter a file path to write to: ");
        String outputF = in.nextLine();

        SimpleReader input = new SimpleReader1L(file);
        SimpleWriter output = new SimpleWriter1L(outputF);

        while (!in.atEOS()) {
            output.println(input.nextLine());
        }

        in.close();
        out.close();
        input.close();
        output.close();
    }
}
