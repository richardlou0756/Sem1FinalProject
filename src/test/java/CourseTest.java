import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseTest {
    /*
    Test Cases for isAssignmentWeightValid():
    1. no assignments -> false (sum = 0)
    2. [100] -> true
    3. [40, 60] -> true
    4. [40, 50] -> false (sum = 90)
    5. [33.3, 33.3, 33.4] -> true (decimals still add up to 100)
     */

    @Test
    void testIsAssignmentWeightValid_noAssignments() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_single100() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        course.addAssignment("Exam", 100);
        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_40And60() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        course.addAssignment("Test", 40);
        course.addAssignment("Exam", 60);
        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_sum90() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        course.addAssignment("Test", 40);
        course.addAssignment("Exam", 50);
        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_decimals() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        course.addAssignment("Assignment01", 33.3);
        course.addAssignment("Assignment02", 33.3);
        course.addAssignment("Assignment03", 33.4);
        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    /*
    Test Cases for addAssignment() (always returns true):
    1. ("Quiz", 40) -> adds assignment
    2. two assignments added -> course has 2, in the order added
     */

    @Test
    void testAddAssignment_addOne() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        boolean expected = true;
        boolean result = course.addAssignment("Test", 40);
        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(1, course.getAssignments().size());
    }

    @Test
    void testAddAssignment_addTwo() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        course.addAssignment("Exam01", 40);
        course.addAssignment("Exam02", 60);
        Assertions.assertEquals(2, course.getAssignments().size());
        Assertions.assertEquals("Exam01", course.getAssignments().get(0).getAssignmentName());
        Assertions.assertEquals("Exam02", course.getAssignments().get(1).getAssignmentName());
    }

    /*
     Test Cases for toSimplifiedString():
    1. "programming one", 3, "Computer Science" -> full string
    2. credits 1.5 -> contains "Credits: 1.5"
     */

    @Test
    void testToSimplifiedString_full() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        String expected = "Course ID: " + course.getCourseId()
                + ", Name: Intro To Programming, Credits: 3.0, Department: Computer Science";
        String result = course.toSimplifiedString();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToSimplifiedString_decimalCredits() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 1.5, department);
        String expected = "Credits: 1.5";
        String result = course.toSimplifiedString();
        Assertions.assertTrue(result.contains(expected));
    }

    /*
    Test Cases for toString():
    1. no assignments & no students -> full string, weights valid = false
    2. ("Exam", 100) -> full string with the assignment line, weights valid = true
    3. two assignments (40 + 50) -> contains both names, weights valid = false
     */

    @Test
    void testToString_noAssignmentsNoStudents() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        String expected = course.toSimplifiedString()
                + "\nAssignments:\n"
                + "Registered Students:\n"
                + "Assignment weights valid: false";
        String result = course.toString();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_oneAssignment() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        course.addAssignment("Exam", 100);
        String expected = course.toSimplifiedString()
                + "\nAssignments:\n"
                + "  " + course.getAssignments().get(0) + "\n"
                + "Registered Students:\n"
                + "Assignment weights valid: true";
        String result = course.toString();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_twoAssignmentsInvalidWeights() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        course.addAssignment("Test", 40);
        course.addAssignment("Exam", 50);
        String result = course.toString();
        Assertions.assertTrue(result.contains("Name: Test"));
        Assertions.assertTrue(result.contains("Name: Exam"));
        Assertions.assertTrue(result.contains("Assignment weights valid: false"));
    }

    // helper method
    private Student makeStudent(String name, Department department) {
        Address address = new Address(8, "Ste-Croix St", "Montreal",
                Address.Province.QC, "H2X1Y4");
        return new Student(name, Student.Gender.FEMALE, address, department);
    }

    /*
    Test Cases for registerStudent():
    1. new student -> true, course has 1 student
    2. same student twice -> second call false, still 1 student
    3. two diff students -> course has 2, in order
     */

    @Test
    void testRegisterStudent_newStudent() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        Student student = makeStudent("richard liu", department);
        boolean expected = true;
        boolean result = course.registerStudent(student);
        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    void testRegisterStudent_sameStudentTwice() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        Student student = makeStudent("richard liu", department);
        course.registerStudent(student);
        boolean expected = false;
        boolean result = course.registerStudent(student);
        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    void testRegisterStudent_twoDiffStudentsInOrder() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        Student richard = makeStudent("richard liu", department);
        Student kevin = makeStudent("kevin nguyen", department);
        course.registerStudent(richard);
        course.registerStudent(kevin);
        Assertions.assertEquals(2, course.getRegisteredStudents().size());
        Assertions.assertEquals(richard, course.getRegisteredStudents().get(0));
        Assertions.assertEquals(kevin, course.getRegisteredStudents().get(1));
    }

    /*
    Test Cases for calcStudentsAverage():
    1. Midterm 40%, Exam 60% -> [86]
    2. Ava 80%/90%, Ben 70%/60% -> [86, 64]
    3. a null score -> counts as 0
    4. no students -> []
    5. no assignments, 1 student -> [0]
     */

    @Test
    void testCalcStudentsAverage_oneStudent() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        course.addAssignment("Midterm", 40);
        course.addAssignment("Final Exam", 60);
        course.registerStudent(makeStudent("richard liu", department));
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);
        int[] expected = {86};
        int[] result = course.calcStudentsAverage();
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_twoStudents() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming One", 3, department);
        course.addAssignment("Midterm", 40);
        course.addAssignment("Final Exam", 60);
        course.registerStudent(makeStudent("richard liu", department));
        course.registerStudent(makeStudent("kevin nguyen", department));
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);
        course.getAssignments().get(0).getScores().set(1, 70);
        course.getAssignments().get(1).getScores().set(1, 60);
        int[] expected = {86, 64};
        int[] result = course.calcStudentsAverage();
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_nullScore() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        course.addAssignment("Midterm", 40);
        course.addAssignment("Final Exam", 60);
        course.registerStudent(makeStudent("richard liu", department));
        course.getAssignments().get(1).getScores().set(0, 90);
        int[] expected = {54};
        int[] result = course.calcStudentsAverage();
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_noStudents() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        course.addAssignment("Super Duper Exam", 100);
        int[] expected = {};
        int[] result = course.calcStudentsAverage();
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_noAssignments() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        course.registerStudent(makeStudent("richard liu", department));
        int[] expected = {0};
        int[] result = course.calcStudentsAverage();
        Assertions.assertArrayEquals(expected, result);
    }
}
