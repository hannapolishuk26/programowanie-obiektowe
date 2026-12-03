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
        String napis = "Mam urodziny w lipsu";
        System.out.println("Liczba slów wynosi: " + wordCount(napis));
    }

    //zad1 - Silnia iteracyjnie
    public static int silniaIteracyjna(int n) {
        int wynik = 1;
        for (int i = 1; i <= n; i++) {
            wynik = wynik * i;
        }
        return wynik;
    }

    //zad1 - Silnia rekurencyjnie
    public static int silniaRekurencyjna(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * silniaRekurencyjna(n - 1);
    }

    //zad 2 Fibonacci iteracyjnie
    public static int fibonacciIteracyjna(int n) {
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
        for (int i = 0; i <= gdzie.length() - co.length(); i++) {
            int j = 0;
            while (j < co.length() && gdzie.charAt(i + j) == co.charAt(j)) {
                j++;
            }
            if (j == co.length()) {
                return i;
            }
        }
        return -1;
    }

    //zad6
    static int wordCount(String text2) {
        if (text2 == null || text2.isEmpty()) {
            return 0;
        }
        int count = 0;
        boolean inWord = false;
        for (int i = 0; i < text2.length(); i++) {
            char znak2 = text2.charAt(i);
            if (Character.isWhitespace(znak2)) {
                inWord = false;
            } else if (!inWord) {
                inWord = true;
                count++;
            }
        }
        return count;
    }
}


