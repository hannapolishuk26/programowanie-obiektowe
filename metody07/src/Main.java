public class Main {

    public static void main(String[] args) {

        //zad1
        System.out.println("Silnia iteracyjnie: " + silniaIteracyjna(5));
        System.out.println("Silnia rekurencyjnie: " + silniaRekurencyjna(5));

        //zad2
        System.out.println("Fibonacci iteracyjnie: " + fibonacciIteracyjna(6));
        System.out.println("Fibonacci rekurencyjnie: " + fibonacciRekurencyjna(6));

        //zad3
        System.out.println("Pozycja znaku: " + strpos("programowanie", 'g'));

        //zad4
        System.out.println("Zmiana liter: " + flipCase("Ala Ma Kota"));

        //zad5
        System.out.println("Pozycja tekstu: " + strfind("programowanie", "gram"));

        //zad6
        System.out.println("Liczba slow: " + wordCount("Ala ma kota"));

        // zad7
        String[] slowa = podzielNaSlowa("Ala ma kota");

        for (int i = 0; i < slowa.length; i++) {
            System.out.println(slowa[i]);
        }
        //zad8
        System.out.println("Liczba wystapien: " + strFindAndCount("ala ma ala", "ala"));

        //zad9
        int[] kolor = HTMLColor2RGB("#FF8040");
        System.out.println("Czerwony: " + kolor[0]);
        System.out.println("Zielony: " + kolor[1]);
        System.out.println("Niebieski: " + kolor[2]);
    }

    //zad1 - Silnia iteracyjnie
    public static int silniaIteracyjna(int n) {
        if (n < 0) {
            return -1;
        }
        int wynik = 1;

        for (int i = 1; i <= n; i++) {
            wynik = wynik * i;
        }
        return wynik;
    }

    //zad1 - Silnia rekurencyjnie
    public static int silniaRekurencyjna(int n) {
        if (n < 0) {
            return -1;
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * silniaRekurencyjna(n - 1);
    }

    //zad 2 Fibonacci iteracyjnie
    public static int fibonacciIteracyjna(int n) {
        if (n < 0) {
            return -1;
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        int a = 0;
        int b = 1;
        int wynik = 0;
        for (int i = 2; i <= n; i++) {
            wynik = a + b;
            a = b;
            b = wynik;
        }
        return wynik;
    }

    //zad2 Fibonacci rekurencyjnie
    public static int fibonacciRekurencyjna(int n) {
        if (n < 0) {
            return -1;
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacciRekurencyjna(n - 1) + fibonacciRekurencyjna(n - 2);
    }

    //zad3
    public static int strpos(String text, char z) {
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == z) {
                return i;
            }
        }
        return -1;
    }

    //zad4
    public static String flipCase(String text) {
        String wynik = "";

        for (int i = 0; i < text.length(); i++) {
            char znak = text.charAt(i);
            if (Character.isLowerCase(znak)) {
                wynik = wynik + Character.toUpperCase(znak);
            } else if (Character.isUpperCase(znak)) {
                wynik = wynik + Character.toLowerCase(znak);
            } else {
                wynik = wynik + znak;
            }
        }
        return wynik;
    }

    //zad5
    public static int strfind(String gdzie, String co) {
        if (co.length() == 0) {
            return 0;
        }
        for (int i = 0; i <= gdzie.length() - co.length(); i++) {
            boolean znaleziono = true;
            for (int j = 0; j < co.length(); j++) {
                if (gdzie.charAt(i + j) != co.charAt(j)) {
                    znaleziono = false;
                    break;
                }
            }
            if (znaleziono) {
                return i;
            }
        }
        return -1;
    }

    //zad6
    public static int wordCount(String text) {
        int liczbaSlow = 0;
        boolean wSlowie = false;
        for (int i = 0; i < text.length(); i++) {
            char znak = text.charAt(i);
            if (!Character.isWhitespace(znak)) {
                if (wSlowie == false) {
                    liczbaSlow++;
                    wSlowie = true;
                }
            } else {
                wSlowie = false;
            }
        }
        return liczbaSlow;
    }

    //zad7
    public static String[] podzielNaSlowa(String tekst) {
        int liczbaSlow = wordCount(tekst);
        String[] slowa = new String[liczbaSlow];
        int indeksSlowa = 0;
        int poczatek = -1;
        for (int i = 0; i <= tekst.length(); i++) {
            if (i < tekst.length() && !Character.isWhitespace(tekst.charAt(i))) {
                if (poczatek == -1) {
                    poczatek = i;
                }
            } else {
                if (poczatek != -1) {
                    slowa[indeksSlowa] = tekst.substring(poczatek, i);
                    indeksSlowa++;
                    poczatek = -1;
                }
            }
        }
        return slowa;
    }
    //zad8
    public static int strFindAndCount(String gdzie, String co) {
        if (co.length() == 0) {
            return 0;
        }
        int licznik = 0;
        for (int i = 0; i <= gdzie.length() - co.length(); i++) {
            boolean znaleziono = true;
            for (int j = 0; j < co.length(); j++) {
                if (gdzie.charAt(i + j) != co.charAt(j)) {
                    znaleziono = false;
                    break;
                }
            }
            if (znaleziono) {
                licznik++;
                i = i + co.length() - 1;
            }
        }
        return licznik;
    }


        //ZADANIE NA 6
        public static int[] HTMLColor2RGB(String color) {
            int czerwony = Integer.parseInt(color.substring(1, 3), 16);
            int zielony = Integer.parseInt(color.substring(3, 5), 16);
            int niebieski = Integer.parseInt(color.substring(5, 7), 16);
            int[] rgb = {czerwony, zielony, niebieski};
            return rgb;
        }
}
