
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
  @author   dasavina
  @project   RomanToInteger
  @class  RomanNumeral
  @version  1.0.0
  @since 31.10.25 - 20:55
*/

public enum RomanNumeral {
    M(1000),
    CM(900),
    D(500),
    CD(400),
    C(100),
    XC(90),
    L(50),
    XL(40),
    X(10),
    IX(9),
    V(5),
    IV(4),
    I(1);

    private final int value;

    RomanNumeral(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static List<RomanNumeral> getReverseSortedValues() {
        List<RomanNumeral> list = Arrays.asList(values());
        Collections.sort(list, (a, b) -> b.value - a.value);
        return list;
    }
}
