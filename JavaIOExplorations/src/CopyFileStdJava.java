import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * Program to copy a text file into another file.
 *
 * @author Put your name here
 *
 */
public final class CopyFileStdJava {

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private CopyFileStdJava() {
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments: input-file-name output-file-name
     */
    public static void main(String[] args) {

        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        String file = "";
        String outputF = "";

        System.out.println("Enter a file to read from: ");
        file = args[0];
        System.out.println("Enter a file to write to: ");
        outputF = args[1];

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
