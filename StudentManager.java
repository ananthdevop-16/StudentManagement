import java.util.ArrayList;
import java.util.List;

public class StudentManager {

    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void displayStudents() {
        for (Student student : students) {
            student.display();
        }
    }

    public void searchStudentById(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                student.display();
                return;
            }
        }

        System.out.println("Student not found!");
    }
}