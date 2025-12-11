import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class KalibracjaTest {
    @Test
    void testWyodrebnijCyfry() {
        assertEquals(List.of(1, 2, 3), Kalibracja.wyodrebnijCyfry("a1b2c3"));
        assertEquals(List.of(), Kalibracja.wyodrebnijCyfry("abc"));
        assertEquals(List.of(9, 0), Kalibracja.wyodrebnijCyfry("9xyz0"));
    }

    @Test
    void testObliczWartoscKalibracyjna() {
        assertEquals(12, Kalibracja.obliczWartoscKalibracyjna("1abc2"));
        assertEquals(38, Kalibracja.obliczWartoscKalibracyjna("pqr3stu8vwx"));
        assertEquals(15, Kalibracja.obliczWartoscKalibracyjna("a1b2c3d4e5f"));
        assertEquals(77, Kalibracja.obliczWartoscKalibracyjna("treb7uchet"));
        assertEquals(0, Kalibracja.obliczWartoscKalibracyjna("brak cyfr"));
    }

    @Test
    void testSumaWartosciKalibracyjnych() {
        List<String> linie = List.of(
                "1abc2",
                "pqr3stu8vwx",
                "a1b2c3d4e5f",
                "treb7uchet"
        );

        assertEquals(142, Kalibracja.sumaWartosciKalibracyjnych(linie));
    }
}
