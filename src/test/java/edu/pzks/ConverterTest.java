
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
  @author   dasavina
  @project   RomanToInteger
  @class  ConverterTest
  @version  1.0.0
  @since 31.10.25 - 20:55
*/

public class ConverterTest {

    @Test
    public void testConvertToRoman() {
        assertEquals("I", Converter.convertToRoman(1));
        assertEquals("V", Converter.convertToRoman(5));
        assertEquals("X", Converter.convertToRoman(10));
        assertEquals("L", Converter.convertToRoman(50));
        assertEquals("C", Converter.convertToRoman(100));
        assertEquals("D", Converter.convertToRoman(500));
        assertEquals("M", Converter.convertToRoman(1000));

        assertEquals("IV", Converter.convertToRoman(4));
        assertEquals("IX", Converter.convertToRoman(9));
        assertEquals("XL", Converter.convertToRoman(40));
        assertEquals("XC", Converter.convertToRoman(90));
        assertEquals("CD", Converter.convertToRoman(400));
        assertEquals("CM", Converter.convertToRoman(900));
        assertEquals("XLII", Converter.convertToRoman(42));
        assertEquals("XCIX", Converter.convertToRoman(99));
        assertEquals("MCMXCIV", Converter.convertToRoman(1994));
    }

    @Test
    public void testConvertToRoman_outOfRange() {
        assertThrows(IllegalArgumentException.class, () -> Converter.convertToRoman(0));
        assertThrows(IllegalArgumentException.class, () -> Converter.convertToRoman(4001));
    }

    @Test
    public void testRomanToArabic() {
        assertEquals(1, Converter.romanToArabic("I"));
        assertEquals(5, Converter.romanToArabic("V"));
        assertEquals(10, Converter.romanToArabic("X"));
        assertEquals(50, Converter.romanToArabic("L"));
        assertEquals(100, Converter.romanToArabic("C"));
        assertEquals(500, Converter.romanToArabic("D"));
        assertEquals(1000, Converter.romanToArabic("M"));
        assertEquals(4, Converter.romanToArabic("IV"));
        assertEquals(9, Converter.romanToArabic("IX"));
        assertEquals(40, Converter.romanToArabic("XL"));
        assertEquals(90, Converter.romanToArabic("XC"));
        assertEquals(400, Converter.romanToArabic("CD"));
        assertEquals(900, Converter.romanToArabic("CM"));
        assertEquals(42, Converter.romanToArabic("XLII"));
        assertEquals(99, Converter.romanToArabic("XCIX"));
        assertEquals(1994, Converter.romanToArabic("MCMXCIV"));
    }

    @Test
    public void testRomanToArabic_invalidSymbol() {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> Converter.romanToArabic("ABCD"));
        assertTrue(exception.getMessage().contains("incorrect symbol"));
    }


    @Test
    public void testRoundTrip() {
        for (int i = 1; i <= 20; i++) {
            String roman = Converter.convertToRoman(i);
            int back = Converter.romanToArabic(roman);
            assertEquals(i, back);
        }
    }
}
