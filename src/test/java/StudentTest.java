import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {
    // helper
    private Student makeStudent(String name, Department department) {
        Address address = new Address(8, "Ste-Croix St", "Montreal",
                Address.Province.QC, "H2X1Y4");
        return new Student(name, Student.Gender.MALE, address, department);
    }

    /*
    Test Cases for registerCourse():
    1. new course -> true, student has 1 course
    2. same course twice -> second call false, still 1 course
    3. registered -> course has the student too
     */

    @Test
    void testRegisterCourse_newCourse() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        Student student = makeStudent("richard liu", department);
        boolean expected = true;
        boolean result = student.registerCourse(course);
        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(1, student.getRegisteredCourses().size());
    }

    @Test
    void testRegisterCourse_sameCourseTwice() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        Student student = makeStudent("richard liu", department);
        student.registerCourse(course);
        boolean expected = false;
        boolean result = student.registerCourse(course);
        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(1, student.getRegisteredCourses().size());
    }

    @Test
    void testRegisterCourse_courseHasStudent() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        Student student = makeStudent("richard liu", department);
        student.registerCourse(course);
        Assertions.assertTrue(course.getRegisteredStudents().contains(student));
    }

    /*
    Test Cases for dropCourse():
    1. registered course -> true, student has 0 courses
    2. course not registered -> false
    3. dropped -> course no longer has the student
     */

    @Test
    void testDropCourse_registeredCourse() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        Student student = makeStudent("richard liu", department);
        student.registerCourse(course);
        boolean expected = true;
        boolean result = student.dropCourse(course);
        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(0, student.getRegisteredCourses().size());
    }

    @Test
    void testDropCourse_notRegistered() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        Student student = makeStudent("richard liu", department);
        boolean expected = false;
        boolean result = student.dropCourse(course);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_courseLosesStudent() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        Student student = makeStudent("richard liu", department);
        student.registerCourse(course);
        student.dropCourse(course);
        Assertions.assertFalse(course.getRegisteredStudents().contains(student));
    }

    /*
    Test Case for toSimplifiedString():
    "richard liu" -> "Student ID: <id>, Name: Richard Liu, Department: Computer Science"
     */

    @Test
    void testToSimplifiedString() {
        Department department = new Department("Computer Science");
        Student student = makeStudent("ava smith", department);
        String expected = "Student ID: " + student.getStudentId()
                + ", Name: Ava Smith, Department: Computer Science";
        String result = student.toSimplifiedString();
        Assertions.assertEquals(expected, result);
    }

    /*
    Test Case for toString():
    student with 1 registered course -> full string with id, name, gender, address, department and the course line
     */

    @Test
    void testToString() {
        Department department = new Department("Computer Science");
        Course course = new Course("Intro to Programming", 3, department);
        Address address = new Address(1, "Ste-Croix St", "Montreal",
                Address.Province.QC, "H2X1Y4");
        Student student = new Student("richard liu", Student.Gender.MALE, address, department);
        student.registerCourse(course);

        String expected = "Student ID: " + student.getStudentId()
                + ", Name: Richard Liu"
                + ", Gender: MALE"
                + ", Address: " + address
                + ", Department: " + department
                + "\nRegistered Courses:\n"
                + "  " + course.getCourseId() + ", Intro to Programming, Computer Science";
        String result = student.toString();
        Assertions.assertEquals(expected, result);
    }
}
