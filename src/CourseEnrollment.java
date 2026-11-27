import java.util.ArrayList;
import java.util.HashMap;

public class CourseEnrollment {
    private HashMap<String, ArrayList<String>> courses;

    public CourseEnrollment() {
        courses = new HashMap<>();
    }

    public void enrollStudent(String course, String student) {
        if (!courses.containsKey(course)) {
            courses.put(course, new ArrayList<>());
        }
        courses.get(course).add(student);
    }

    public ArrayList<String> getStudents(String course) {
        return courses.getOrDefault(course, new ArrayList<>());
    }

    public boolean dropStudent(String course, String student) {
        if (!courses.containsKey(course)) {
            return false;
        }
        return courses.get(course).remove(student);
    }

    public void printReport() {
        System.out.println("=== Enrollment Report ===");
        for (String course : courses.keySet()) {
            ArrayList<String> students = courses.get(course);

            String label;
            if (students.size() == 1) {
                label = "student";
            } else {
                label = "students";
            }

            System.out.println(course + " (" + students.size() + " " + label + "):");
            for (String student : students) {
                System.out.println("  - " + student);
            }
        }
    }
}
