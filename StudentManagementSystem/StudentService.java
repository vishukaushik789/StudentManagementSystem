import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> studentList = new ArrayList<>();

    public void addStudent(Student s) {
        studentList.add(s);
    }

    public List<Student> getAllStudents() {
        return studentList;
    }

    public void deleteStudent(int id) {
        studentList.removeIf(s -> s.getId() == id);
    }

    public void updateStudent(int id, Student updatedStudent) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == id) {
                studentList.set(i, updatedStudent);
                return;
            }
        }
    }
}