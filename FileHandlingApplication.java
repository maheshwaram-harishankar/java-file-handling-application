import java.io.*;

public class FileHandlingApplication {

    public static void main(String[] args) {

        String inputFile = "input.txt";
        String outputFile = "output.txt";

        int lines = 0;
        int words = 0;
        int characters = 0;

        try {

            FileReader fr = new FileReader(inputFile);
            BufferedReader br = new BufferedReader(fr);

            String line;

            while ((line = br.readLine()) != null) {

                lines++;

                characters += line.length();

                String[] wordArray = line.split("\\s+");

                words += wordArray.length;
            }

            br.close();

            FileWriter fw = new FileWriter(outputFile);

            fw.write("Number of Lines : " + lines + "\n");
            fw.write("Number of Words : " + words + "\n");
            fw.write("Number of Characters : " + characters);

            fw.close();

            System.out.println("Data processed successfully.");
            System.out.println("Output written to output.txt");

        }
        catch (FileNotFoundException e) {

            System.out.println("Input file not found.");

        }
        catch (IOException e) {

            System.out.println("Error while reading/writing file.");

        }

    }
}