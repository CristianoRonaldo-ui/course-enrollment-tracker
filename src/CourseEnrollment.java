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
}
