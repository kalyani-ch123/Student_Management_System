
public class core {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        // Adding students (with duplicate ID)
        manager.addStudent(new Student(101, "Kalyani", 21, 88.5));
        manager.addStudent(new Student(102, "Anita", 22, 91.0));
        manager.addStudent(new Student(103, "Rahul", 20, 75.0));
        manager.addStudent(new Student(101, "Kalyani", 21, 88.5));

        System.out.println("\n--- After Removing Duplicates ---");
        manager.removeDuplicates();
        manager.printReport(manager.getAllStudents());

        System.out.println("\n--- Sorted By Marks (Descending) ---");
        manager.sortStudents(StudentComparators.sortByMarksDesc);
        manager.printReport(manager.getAllStudents());

        System.out.println("\n--- Students With Marks >= 80 ---");
        manager.printReport(manager.filterByMarks(80));

        System.out.println("\n--- Fast Lookup Using HashMap ---");
        System.out.println(manager.getStudentById(102));
    }
}

