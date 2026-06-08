package File_Problem;

import java.io.File;
import java.util.Scanner;

public class DeleteFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Qaysi Fayni o'chiramiz: ");
        String fileName = sc.nextLine();
        File newfile = new File(fileName);
        if (newfile.delete()) {
            System.out.println(newfile.getName() + " File deleted successfully");
        } else {
            System.out.println(newfile.getName() + " File not deleted successfully");
        }

    }
}
