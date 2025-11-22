import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public final class ReverseString {
    private ReverseString() { } // Prevent instantiation
    /**
     * Reverse string program.
     * @param args Command-line arguments (not used).
     */
    public static void main(final String[] args) {
        try {
            // Read from input.txt
            File inputFile = new File("input.txt");
            Scanner scanner = new Scanner(inputFile);

            // Read the whole line (string to reverse)
            String line = "";
            if (scanner.hasNextLine()) {
                line = scanner.nextLine();
            }
            scanner.close();

            // Reverse the string
            String reversed = reverse(line);

            // Write to output.txt
            FileWriter writer = new FileWriter("output.txt");
            writer.write(reversed);
            writer.close();

            System.out.println("Reversed string written to output.txt.");

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    /**
     * Program to reverse string.
     * @param args Command-line arguments (not used).
     * @return Reversed string.
     */
    // Reverse method
    public static String reverse(final String args) {
        StringBuilder reversed = new StringBuilder();

        for (int i = args.length() - 1; i >= 0; i--) {
            reversed.append(args.charAt(i));
        }

        return reversed.toString();
    }
}
