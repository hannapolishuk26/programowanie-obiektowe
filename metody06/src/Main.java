public class Main {

    public static void main(String[] args) {

        // zad1
        int age = 16;
        System.out.println("Mój wiek: " + wyswietlWiek(age));
        // zad2
        String name = "Hanna";
        System.out.println("Nazywam się: " + wyswietlImie(name));
        // zad3
        dzialanieNaliczbach(3, 6);
        // zad4
        int n = 17;
        System.out.println(czyParzysta(n));
        // zad5
        int c = 15;
        System.out.println("Czy liczba jest podzielna na 3 i na 5? " + czyPodzielna(c));
        // zad6
        int number2 = 6;
        System.out.println("Liczba do potęgi 3: " + liczbaDoPotegi(number2));
        // zad7
        int z = 16;
        System.out.println("Pierwiastek z liczby: " + z + " wynosi " + pierwiastekZLiczby(z));
        // zad8
        double odcineka = 4.0;
        double odcinekb = 3.0;
        double odcinekc = 5.0;
        System.out.println("Czy trójkąt jest prostokątny? " + czyProstokatny(odcineka, odcinekb, odcinekc));
        // zad9
        String tekst = "Witaj";
        System.out.println("Ostatni znak: " + ostatniZnak(tekst));
        // zad10
        String slowo = "Kajak";
        System.out.println("Czy słowo jest palindromem? " + czyPalindrom(slowo));
        // zad11
        int[] tablica = {1, 7, 20, 100};
        System.out.println("Suma elementów tablicy: " + sumaTablicy(tablica));
        // zad12
        int liczbaLiterA = zliczWystapienia("Ala ma kota", 'a');
        System.out.println("Liczba wystąpień litery a: " + liczbaLiterA);
    }

    // zad1
    static int wyswietlWiek(int wiek) {
        return wiek;
    }
    // zad2
    static String wyswietlImie(String imie) {
        return imie;
    }
    // zad3
    static void dzialanieNaliczbach(int a, int b) {
        System.out.println("Suma: " + (a + b));
        System.out.println("Różnica: " + (a - b));
        System.out.println("Iloczyn: " + (a * b));
    }
    // zad4
    static boolean czyParzysta(int liczba) {
        if (liczba % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
    // zad5
    static boolean czyPodzielna(int number) {
        if (number % 3 == 0 && number % 5 == 0) {
            return true;
        } else {
            return false;
        }
    }
    // zad6
    static int liczbaDoPotegi(int num2) {
        return num2 * num2 * num2;
    }
    // zad7
    static double pierwiastekZLiczby(int liczbap) {
        return Math.sqrt(liczbap);
    }
    // zad8
    static boolean czyProstokatny(double bok1, double bok2, double bok3) {
        if (bok1 <= 0 || bok2 <= 0 || bok3 <= 0) {
            return false;
        }
        if (bok1 + bok2 <= bok3 || bok1 + bok3 <= bok2 || bok2 + bok3 <= bok1) {
            return false;
        }
        double a2 = bok1 * bok1;
        double b2 = bok2 * bok2;
        double c2 = bok3 * bok3;
        if (Math.abs(a2 + b2 - c2) < 0.000001 ||
                Math.abs(a2 + c2 - b2) < 0.000001 ||
                Math.abs(b2 + c2 - a2) < 0.000001) {
            return true;
        } else {
            return false;
        }
    }

    // zad9
    static char ostatniZnak(String tekst) {
        return tekst.charAt(tekst.length() - 1);
    }

    // zad10
    static boolean czyPalindrom(String slowo) {
        String odwrocone = new StringBuilder(slowo).reverse().toString();
        if (slowo.equalsIgnoreCase(odwrocone)) {
            return true;
        } else {
            return false;
        }
    }

    // zad11
    static int sumaTablicy(int[] tablica) {
        int suma = 0;
        for (int i = 0; i < tablica.length; i++) {
            suma += tablica[i];
        }
        return suma;
    }

    // zad12
    static int zliczWystapienia(String tekst, char znak) {
        int licznik = 0;
        for (int i = 0; i < tekst.length(); i++) {
            if (tekst.charAt(i) == znak) {
                licznik++;
            }
        }
        return licznik;
    }
}
