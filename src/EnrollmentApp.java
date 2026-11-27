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
        System.out.println();
        runTests();
    }

    public static void runTests() {
        System.out.println("=== Running Tests ===");

        // Test 1: enrolling twice in the same course keeps both students
        CourseEnrollment test1 = new CourseEnrollment();
        test1.enrollStudent("CISC124", "Bao");
        test1.enrollStudent("CISC124", "An");
        if (test1.getStudents("CISC124").size() == 2) {
            System.out.println("Test 1 PASS");
        } else {
            System.out.println("Test 1 FAIL");
        }

        // Test 2: an unknown course returns an empty list, not null
        CourseEnrollment test2 = new CourseEnrollment();
        if (test2.getStudents("MATH999").isEmpty()) {
            System.out.println("Test 2 PASS");
        } else {
            System.out.println("Test 2 FAIL");
        }

        // Test 3: dropping a student who is not enrolled returns false
        CourseEnrollment test3 = new CourseEnrollment();
        test3.enrollStudent("CISC124", "Bao");
        boolean result = test3.dropStudent("CISC124", "Linh");
        if (!result && test3.getStudents("CISC124").size() == 1) {
            System.out.println("Test 3 PASS");
        } else {
            System.out.println("Test 3 FAIL");
        }
    }
}
