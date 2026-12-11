import org.example.Course;
import org.example.Department;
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


}
