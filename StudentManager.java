
import java.io.*;
import java.util.*;

public class StudentManager {

    Scanner sc = new Scanner(System.in); // Created a scanner class for user input
    File file = new File("students.txt"); // Created a ref object of file student.txt, 

    // * If you just give a filename (without a full path), like "students.txt", it will look for or create the file in your current working directory.
    
    // addStudent() method 
    public void addStudent() throws IOException { // handeled Input and output exception using throws keyword
        FileWriter fw = new FileWriter(file, true); // true argument is used to tell that append data in the existing file

        System.out.println("Enter the ROll no.:");
        int rollNo = sc.nextInt();
        sc.nextLine(); // ! consume leftover newline

        System.out.println("Enter Student name: ");
        String name = sc.nextLine();

        System.out.println("Enter marks:");
        double marks = sc.nextDouble();

        String data = rollNo + ", " + name + ", " + marks + "\n";

        fw.write(data);
        fw.close();

        System.out.println("Student Added Successfully!\n");
        System.out.println(data);
    }

    // viewStudent() method
    public void viewStudent() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(file));

        String line;

        System.out.println("\nRoll | Name | Marks");
        System.out.println("-------------------");

        while ((line = br.readLine()) != null) {
            String[] data = line.split(","); // its splits the string into parts and store each part in array.  
            // "rollno, name, marks" --> "rollno" , "name" , "marks"

            System.out.println(data[0] + " | " + data[1] + " | " + data[2]);
            System.out.println();
        }

        br.close();
        System.out.println();

    }

    // ! This main funtion is for testing purpose, comment it or delete it after use.
    public static void main(String[] args) {
        StudentManager sm = new StudentManager();

        try {
            // sm.addStudent();
            sm.viewStudent();
        } catch (IOException e) {
            System.out.println("Error while adding student: " + e.getMessage());
        }
    }
}
