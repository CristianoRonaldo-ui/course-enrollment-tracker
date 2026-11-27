public class EnrollmentApp {
    public static void main(String[] args) {
        CourseEnrollment enrollment = new CourseEnrollment();

        enrollment.enrollStudent("CISC124", "Bao");
        enrollment.enrollStudent("CISC124", "An");
        enrollment.enrollStudent("STAT263", "Bao");

        System.out.println("CISC124: " + enrollment.getStudents("CISC124"));
        System.out.println("STAT263: " + enrollment.getStudents("STAT263"));
        System.out.println("MATH999: " + enrollment.getStudents("MATH999"));
    }
}
