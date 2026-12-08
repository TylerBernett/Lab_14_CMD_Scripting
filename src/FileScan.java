import javax.swing.*;
import java.io.File;
import java.util.Scanner;

public class FileScan {

    public static void main(String[] args) {

        File selectedFile;

        // Check for command line argument
        if (args.length > 0) {

            selectedFile = new File(args[0]);

            if (!selectedFile.exists()) {
                System.out.println("File not found: " + args[0]);
                return;
            }

        } else {

            JFileChooser chooser = new JFileChooser();

            int result = chooser.showOpenDialog(null);

            if (result != JFileChooser.APPROVE_OPTION) {
                System.out.println("No file selected.");
                return;
            }

            selectedFile = chooser.getSelectedFile();
        }

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try
        {
            Scanner fileScanner = new Scanner(selectedFile);

            while(fileScanner.hasNextLine())
            {
                String line = fileScanner.nextLine();

                System.out.println(line);

                lineCount++;

                String[] words = line.trim().split("\\s+");

                if(!line.trim().isEmpty())
                {
                    wordCount += words.length;
                }

                charCount += line.length();
            }

            fileScanner.close();

            System.out.println("\n----- FILE SUMMARY -----");
            System.out.println("File Name: " + selectedFile.getName());
            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);
        }
        catch(Exception e)
        {
            System.out.println("Error reading file.");
        }
    }
}