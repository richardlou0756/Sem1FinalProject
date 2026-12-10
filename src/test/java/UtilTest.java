import org.example.Address;
import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.Util;

public class UtilTest {
    /*
    Test Cases:
    1. "jensen huang" -> "Jensen Huang"
    2. "jENsEN hUANg" -> "Jensen Huang"
    3. "COMPUTER SCIENCE AND MATH" -> "Computer Science And Math"
    4. "science" -> "Science"
    5. "    jensen    huang    " -> "Jensen Huang"
    6. null -> null
    7. "  " -> "  "
     */

    @Test
    void testToTitleCase_fullName() {
        String str = "jensen huang";
        String expected = "Jensen Huang";
        String result = Util.toTitleCase(str);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_mixedCase() {
        String str = "jENsEN hUANg";
        String expected = "Jensen Huang";
        String result = Util.toTitleCase(str);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_allCaps() {
        String str = "COMPUTER SCIENCE AND MATH";
        String expected = "Computer Science And Math";
        String result = Util.toTitleCase(str);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_oneWord() {
        String str = "science";
        String expected = "Science";
        String result = Util.toTitleCase(str);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_extraSpaces() {
        String str = "    jensen    huang    ";
        String expected = "Jensen Huang";
        String result = Util.toTitleCase(str);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_nullStaysNull() {
        String str = null;
        String expected = null;
        String result = Util.toTitleCase(str);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_blank() {
        String str = "  ";
        String expected = "  ";
        String result = Util.toTitleCase(str);
        Assertions.assertEquals(expected, result);
    }
}
