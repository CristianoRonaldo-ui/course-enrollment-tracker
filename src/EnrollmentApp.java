public class EnrollmentApp {
    public static void main(String[] args) {
        CourseEnrollment enrollment = new CourseEnrollment();

        enrollment.enrollStudent("CISC124", "Bao");
        enrollment.enrollStudent("CISC124", "An");
        enrollment.enrollStudent("STAT263", "Bao");

        System.out.println("CISC124: " + enrollment.getStudents("CISC124"));
        System.out.println("STAT263: " + enrollment.getStudents("STAT263"));
        System.out.println("MATH999: " + enrollment.getStudents("MATH999"));
        System.out.println();
        System.out.println("Drop An from CISC124: " + enrollment.dropStudent("CISC124", "An"));
        System.out.println("Drop Linh from CISC124: " + enrollment.dropStudent("CISC124", "Linh"));
        System.out.println("Drop Bao from MATH999: " + enrollment.dropStudent("MATH999", "Bao"));
        System.out.println("CISC124 after drop: " + enrollment.getStudents("CISC124"));
        enrollment.enrollStudent("CISC124", "Linh");
        System.out.println();
        enrollment.printReport();
    }
}
