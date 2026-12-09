import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    /*
    Test Cases:
    1. null -> false
    2. "" -> false
    3. " " -> true
    4. "science" -> true
    5. "Art Department" -> true
    6. "MATH101" -> false
    7. "French & English" -> false
     */

    @Test
    void testIsDepartmentNameValid_null() {
        String departmentName = null;
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_empty() {
        String departmentName = "";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_blank() {
        String departmentName = " ";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_letters() {
        String departmentName = "science";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_lettersAndSpace() {
        String departmentName = "Art Department";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_numbers() {
        String departmentName = "MATH101";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_symbol() {
        String departmentName = "French & English";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }
}
