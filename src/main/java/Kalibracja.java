import java.util.ArrayList;
import java.util.List;

public class Kalibracja {
    public static List<Integer> wyodrebnijCyfry(String linia){
        List<Integer> cyfry = new ArrayList<>();
        for (char znak : linia.toCharArray()){
            if (Character.isDigit(znak)){
                cyfry.add(Character.getNumericValue(znak));
            }
        }
        return cyfry;
    }
}
