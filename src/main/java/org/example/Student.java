package org.example;

import lombok.*;
import util.Util;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    List<Course> registeredCourses;
    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * converts and sets a student name to title case if it isn't already
     * @param studentName the new student name in title case
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * registers a course to a student
     * @param course the course in which the student needs to be registered
     * @return if the student has already been registered to this course beforehand (false)
     * or if the student has successfully been registered to the course (true).
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.add(course);
        course.registerStudent(this);
        return true;
    }

    /**
     * drops a course for a student and removes all strings attached to that course.
     * @param course the course to be dropped
     * @return if the student is not registered in this course (false)
     * or if the student has successfully dropped the course (true).
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        int index = course.getRegisteredStudents().indexOf(this);
        for (Assignment a : course.getAssignments()) {
            a.getScores().remove(index);
        }
        course.getFinalScores().remove(index);
        course.getRegisteredStudents().remove(index);
        registeredCourses.remove(course);
        return true;
    }

    /**
     * Converts this student to a short and simple string
     * @return the simple string
     */
    public String toSimplifiedString() {
        return "Student ID: " + studentId
                + ", Name: " + studentName
                + ", Department: " + department.getDepartmentName();
    }

    /**
     * converts a student to a string that contains the studentId, the studentName,
     * the gender, the address and the department,
     * and the registeredCourses (only the courseId, the courseName, and the departmentName).
     * @return the detailed string for a student
     */
    @Override
    public String toString() {
        String result = "Student ID: " + studentId
                + ", Name: " + studentName
                + ", Gender: " + gender
                + ", Address: " + address
                + ", Department: " + department
                + "\nRegistered Courses:\n";
        for (Course c : registeredCourses) {
            result = result + "  " + c.getCourseId()
                    + ", " + c.getCourseName()
                    + ", " + c.getDepartment().getDepartmentName() + "\n";
        }
        return result.trim();
    }
}
