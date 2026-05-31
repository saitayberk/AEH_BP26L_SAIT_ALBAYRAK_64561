import java.io.*;
import java.util.Scanner;

public class MyTwelfthApp {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        while (true) {

            try {

                System.out.print("Input file name: ");
                String inputFile = keyboard.nextLine();

                System.out.print("Output file name: ");
                String outputFile = keyboard.nextLine();

                BufferedReader reader = new BufferedReader(new FileReader(inputFile));

                int lineCount = 0;

                while (reader.readLine() != null) {
                    lineCount++;
                }

                reader.close();

                System.out.println("Number of lines: " + lineCount);

                PrintWriter writer = new PrintWriter(outputFile);

                writer.println("Input file: " + inputFile);
                writer.println("Number of lines: " + lineCount);

                writer.close();

                break;

            } catch (FileNotFoundException e) {

                System.out.println("File not found. Try again.");

            } catch (IOException e) {

                System.out.println("Error while reading file.");
            }
        }
    }
}