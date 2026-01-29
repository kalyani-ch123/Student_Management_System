
import java.util.*;

public class StudentManager {

    private List<Student> studentList = new ArrayList<>();
    private Map<Integer, Student> studentMap = new HashMap<>();

    // Add student
    public void addStudent(Student student) {
        studentList.add(student);
        studentMap.put(student.getId(), student);
    }

    // Remove duplicates using Set
    public void removeDuplicates() {
        Set<Student> set = new HashSet<>(studentList);
        studentList = new ArrayList<>(set);
    }

    // Get student by ID (fast lookup)
    public Student getStudentById(int id) {
        return studentMap.get(id);
    }

    // Sort students
    public void sortStudents(Comparator<Student> comparator) {
        studentList.sort(comparator);
    }

    // Filter students (marks above threshold)
    public List<Student> filterByMarks(double minMarks) {
        List<Student> result = new ArrayList<>();
        for (Student s : studentList) {
            if (s.getMarks() >= minMarks) {
                result.add(s);
            }
        }
        return result;
    }

    // Print formatted report
    public void printReport(List<Student> list) {
        System.out.println("ID    Name            Age   Marks");
        System.out.println("----------------------------------");
        for (Student s : list) {
            System.out.println(s);
        }
    }

    public List<Student> getAllStudents() {
        return studentList;
    }
}

