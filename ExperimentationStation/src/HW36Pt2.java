import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * Java util implementation.
 */
public class HW36Pt2 {
    /**
     *
     * @param args
     * @throws IOException
     */
    public static void main(String[] args) {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        String file = "";
        String outputF = "";

        try {
            System.out.println("Enter a file to read from: ");
            file = in.readLine();
            System.out.println("Enter a file to write to: ");
            outputF = in.readLine();
        } catch (IOException e) {
            System.err.println("Error reading next line.");
        }

        BufferedReader input;
        PrintWriter output;

        try {
            input = new BufferedReader(new FileReader(file));
        } catch (IOException e) {
            System.err.println("File does not exist " + e);
            return;
        }
        try {
            output = new PrintWriter(new BufferedWriter(new FileWriter(outputF)));
            String next = input.readLine();
            while (next != null) {
                output.println(next);
                next = input.readLine();
            }
            output.close();
        } catch (IOException e) {
            System.err.println("Error reading from file " + e);
        }
        try {
            input.close();
            in.close();
        } catch (IOException e) {
            System.err.println("Error closing file " + e);
        }

    }
}
