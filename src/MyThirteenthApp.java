import java.io.*;
import java.util.*;

public class MyThirteenthApp {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        while (true) {

            try {

                System.out.print("Input file name: ");
                String inputFile = keyboard.nextLine();

                System.out.print("Output file name: ");
                String outputFile = keyboard.nextLine();

                BufferedReader reader = new BufferedReader(new FileReader(inputFile));

                Map<String, Integer> words = new HashMap<>();
                int totalWords = 0;

                String line;

                while ((line = reader.readLine()) != null) {

                    String[] parts = line.split("\\s+");

                    for (String word : parts) {

                        if (!word.isEmpty()) {

                            totalWords++;

                            word = word.toLowerCase();

                            words.put(word,
                                    words.getOrDefault(word, 0) + 1);
                        }
                    }
                }

                reader.close();

                System.out.println("Total words: " + totalWords);

                PrintWriter writer = new PrintWriter(outputFile);

                writer.println("Total words: " + totalWords);

                for (String word : words.keySet()) {

                    String result =
                            word + " = " + words.get(word);

                    System.out.println(result);
                    writer.println(result);
                }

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