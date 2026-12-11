package org.example;

import util.Util;
import java.util.ArrayList;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Course {
    @EqualsAndHashCode.Include
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;
    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = "C-" + department.getDepartmentId() + "-" + String.format("%02d", nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * converts and sets a course name to title case if it isn't already
     * @param courseName the inputted course name
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * checks if the sum of weights of all assignments of that course equals to 100%
     * @return if the weights of all assignments of that course equals to 100% or not (true/false)
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;
        for (Assignment a : assignments) {
            sum = sum + a.getWeight();
        }
        return Math.abs(sum - 100) < 0.001;
    }

    /**
     * adds a student to the student list of the course if they are not registered yet,
     * also add a new null element to each assignment of this course,
     * and add a new null element for the finalScores.
     * @param student the given student that has or has not been registered to the course
     * @return if the student has successfully been registered to the course, etc.
     * or if the student has already been registered which, in that case, do nothing. (true/false)
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);
        for (Assignment a : assignments) {
            a.getScores().add(null);
        }
        finalScores.add(null);
        return true;
    }

    /**
     * calculates the weighted average score of every student in a course.
     * I assumed it was for every student since it returns int[]
     * even though it says for "a student".
     * @return an array with one weighted average per student, in the same order as registeredStudents.
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            double total = 0;
            for (Assignment a : assignments) {
                Integer score = a.getScores().get(i);
                if (score != null) {
                    total = total + score * a.getWeight() / 100;
                }
            }
            averages[i] = (int) Math.round(total);
        }
        return averages;
    }

    /**
     * adds a new assignment to the course
     * and a null score is added for every student who is already registered.
     * @param assignmentName the given assignment name
     * @param weight the weight of the new assignment
     * @return always returns true.
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    /**
     * generates random scores for every assignment and every student,
     * then calculates and stores the final score of each student
     * in finalScores in the same order.
     */
    public void generateScores() {
        for (Assignment a : assignments) {
            a.generateRandomScore();
        }
        int[] averages = calcStudentsAverage();
        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    /**
     * displays the scores of a course in a table, with the assignment averages
     * and student weighted averages aka final scores.
     */
    public void displayScores() {
        // Title
        System.out.println("Course: " + courseName + " (" + courseId + ")");

        // categorization header row for assignments/final score
        System.out.printf("%-20s", "");
        for (Assignment a : assignments) {
            System.out.printf("%14s", a.getAssignmentName());
        }
        System.out.printf("%14s\n", "Final Score");

        // one row per student
        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-20s", registeredStudents.get(i).getStudentName());
            for (Assignment a : assignments) {
                System.out.printf("%14s", scoreToText(a.getScores().get(i)));
            }
            System.out.printf("%14s%n", scoreToText(finalScores.get(i)));
        }

        // average row
        System.out.printf("%-20s", "Average");
        for (Assignment a : assignments) {
            System.out.printf("%14d", Math.round(a.calcAssignmentAvg()));
        }
        System.out.println();
    }

    /**
     * helper method for displayScores that turns a score into text
     * @param score the score, which can be null
     * @return the score as a string, or "-" if the score is null.
     */
    private String scoreToString(Integer score) {
        if (score == null) {
            return "-";
        }
        return "" + score;
    }

    /**
     * converts a course to a simplified string
     * @return a string with the course ID, name, credits and department name
     */
    public String toSimplifiedString() {
        return "Course ID: " + courseId
                + ", Name: " + courseName
                + ", Credits: " + credits
                + ", Department: " + department.getDepartmentName();
    }

    /**
     * converts a course to a string that contains the courseId, the courseName,
     * the credits, the departmentName the assignments,
     * the registeredStudents (only the studentId, the studentName and the departmentName),
     * and a line to show if the current isAssignmentWeightValid is valid or not.
     * @return the detailed string of the course.
     */
    @Override
    public String toString() {
        String result = toSimplifiedString() + "\nAssignments:\n";
        for (Assignment a : assignments) {
            result = result + "  " + a + "\n";
        }
        result = result + "Registered Students:\n";
        for (Student s : registeredStudents) {
            result = result + "  " + s.toSimplifiedString() + "\n";
        }
        result = result + "Assignment weights valid: " + isAssignmentWeightValid();
        return result;
    }
}
