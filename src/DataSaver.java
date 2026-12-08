import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        ArrayList<String> records = new ArrayList<>();

        boolean done = false;

        while (!done)
        {
            String firstName = SafeInput.getNonZeroLenString(in, "Enter your first name: ");

            String lastName = SafeInput.getNonZeroLenString(in, "Enter your last name: ");

            String id = SafeInput.getRegExString(in, "Enter your 6 digit ID", "\\d{6}");

            String email = SafeInput.getNonZeroLenString(in, "Enter your email");

            int birthYear = SafeInput.getInt(in, "Enter your birth year");

            String record = firstName + "," + lastName + "," + id + "," + email + "," + birthYear;

            records.add(record);

            done = !SafeInput.getYNConfirm(in, "Would you like to add another record?");
        }

        String fileName = SafeInput.getNonZeroLenString(in, "Enter the file name: ");

        fileName = fileName + ".csv";

        try
        {
            FileWriter writer = new FileWriter("src/" + fileName);

            for(String record : records)
            {
                writer.write(record + "\n");
            }

            writer.close();

            System.out.println("File saved successfully.");
        }
        catch(Exception e)
        {
            System.out.println("Error saving file.");
        }
    }
}
