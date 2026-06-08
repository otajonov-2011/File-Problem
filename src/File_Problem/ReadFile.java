package File_Problem;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFile {
    public static void main(String[] args) {

        File newfile = new File("C:\\Users\\Q.BEHRUZ\\IdeaProjects\\May\\New.txt");
        try (Scanner myReader = new Scanner(newfile)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                System.out.println(data);
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
