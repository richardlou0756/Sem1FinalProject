import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssignmentTest {
    /*
    Test Cases for calcAssignmentAvg():
    1. [80, 90, 70] -> 80.0
    2. [3, 4] -> 3.5
    3. [80, null, 90] -> 85.0
    4. [] -> 0.0
    5. [null, null] -> 0.0
    6. [95] -> 95.0
    */

    @Test
    void testCalcAssignmentAvg_normal() {
        Assignment assignment = new Assignment("Quiz One", 10);
        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(70);
        double expected = 80.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAvg_decimalResult() {
        Assignment assignment = new Assignment("Quiz One", 10);
        assignment.getScores().add(3);
        assignment.getScores().add(4);
        double expected = 3.5;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAvg_ignoresNull() {
        Assignment assignment = new Assignment("Quiz One", 10);
        assignment.getScores().add(80);
        assignment.getScores().add(null);
        assignment.getScores().add(90);
        double expected = 85.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAvg_empty() {
        Assignment assignment = new Assignment("Quiz One", 10);
        double expected = 0.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAvg_allNull() {
        Assignment assignment = new Assignment("Quiz One", 10);
        assignment.getScores().add(null);
        assignment.getScores().add(null);
        double expected = 0.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAvg_singleScore() {
        Assignment assignment = new Assignment("Quiz One", 10);
        assignment.getScores().add(95);
        double expected = 95.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result, 0.001);
    }
}
