// Here are some operations related to students.

import java.io.IOException;                        // handling file related exceptions

public interface StudentsOperations {

    
    void addStudent() throws IOException;

    void viewStudents() throws IOException;

    void searchStudent() throws IOException;

    void deleteStudent() throws IOException;
    
} 