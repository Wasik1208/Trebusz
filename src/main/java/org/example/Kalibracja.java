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

    public static int obliczWartoscKalibracyjna(String linia){
        List<Integer> cyfry = wyodrebnijCyfry(linia);
        if (cyfry.isEmpty()){
            return 0;
        }
        int pierwsza = cyfry.get(0);
        int ostatnia = cyfry.get(cyfry.size() -1);
        int wynik = pierwsza * 10 + ostatnia;
        return wynik;
    }

    public static int sumaWartosciKalibracyjnych(List<String> linie){
        int suma = 0;

        for (int i = 0; i < linie.size(); i++) {
            String linia = linie.get(i);
            int wartosc = obliczWartoscKalibracyjna(linia);
            suma = suma + wartosc;
        }
        return suma;
    }
}

