import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // zad1
        int[] tablicaParzysta = {10, 20, 30, 40, 50, 60};
        String[] tablicaNieparzysta = {"Banan", "Jabłko", "Brzoskwinia"};
        System.out.println("Co drugi element z tablicy liczb:");
        for (int i = 0; i < tablicaParzysta.length; i += 2) {
            System.out.println(tablicaParzysta[i]);
        }
        System.out.println("Co drugi element z tablicy tekstowej:");
        for (int i = 0; i < tablicaNieparzysta.length; i += 2) {
            System.out.println(tablicaNieparzysta[i]);
        }
        // zad2
        int[] tablicaNajwieksza = {2, 6, 8, 1, 0, 5, 7, 11};
        int max = tablicaNajwieksza[0];
        for (int i = 1; i < tablicaNajwieksza.length; i++) {
            if (tablicaNajwieksza[i] > max) {
                max = tablicaNajwieksza[i];
            }
        }
        System.out.println("Największy element tablicy: " + max);

        // zad3
        String[] produkty = {"Mleko", "Chleb", "Pomidory", "Cukierki"};
        for (String produkt : produkty) {
            System.out.println(produkt.toUpperCase());
        }

        // zad4
        System.out.println("Podaj 5 słów:");
        String[] slowa = new String[5];
        for (int i = 0; i < slowa.length; i++) {
            System.out.print("Słowo " + (i + 1) + ": ");
            slowa[i] = scanner.next();
        }
        System.out.println("Słowa w odwrotnej kolejności, z odwróconymi literami:");
        for (int i = slowa.length - 1; i >= 0; i--) {
            String odwroconeSlowo =
                    new StringBuilder(slowa[i]).reverse().toString();
            System.out.print(odwroconeSlowo + " ");
        }
        System.out.println();

        // zad5
        System.out.println("Podaj 8 liczb całkowitych:");
        int[] liczbysort = new int[8];
        for (int i = 0; i < liczbysort.length; i++) {
            System.out.print("Liczba " + (i + 1) + ": ");
            liczbysort[i] = scanner.nextInt();
        }
        for (int i = 0; i < liczbysort.length - 1; i++) {
            for (int j = 0; j < liczbysort.length - 1 - i; j++) {
                if (liczbysort[j] > liczbysort[j + 1]) {
                    int temp = liczbysort[j];
                    liczbysort[j] = liczbysort[j + 1];
                    liczbysort[j + 1] = temp;
                }
            }
        }
        System.out.println("Liczby posortowane rosnąco:");
        for (int i = 0; i < liczbysort.length; i++) {
            System.out.println(liczbysort[i]);
        }
        // zad6
        System.out.println("Podaj 5 liczb, a program obliczy silnię każdej z nich.");
        int[] tabsilnia = new int[5];
        for (int i = 0; i < tabsilnia.length; i++) {
            System.out.print("Liczba " + (i + 1) + ": ");
            tabsilnia[i] = scanner.nextInt();
        }
        for (int i = 0; i < tabsilnia.length; i++) {
            int silnia = 1;
            for (int j = 1; j <= tabsilnia[i]; j++) {
                silnia = silnia * j;
            }
            System.out.println("Silnia z liczby " + tabsilnia[i] + " wynosi: " + silnia);
        }

        // zad7
        String[] lekcje = {"Matematyka", "Polski", "Chemia", "WF", "Angielski"};
        String[] lessons = {"Matematyka", "Polski", "Chemia", "WF", "Angielski"};
        boolean czySaTakieSame = Arrays.equals(lekcje, lessons);
        if (czySaTakieSame) {
            System.out.println("Tablice są takie same");
        } else {
            System.out.println("Tablice są różne");
        }

        // zad8
        int[] tablica = new int[10];
        for (int i = 0; i < tablica.length; i++) {
            tablica[i] = random.nextInt(21) - 10;
        }
        System.out.println("Zawartość tablicy:");
        for (int liczba : tablica) {
            System.out.print(liczba + " ");
        }
        System.out.println();
        int maxTablicy = tablica[0];
        int min = tablica[0];
        int suma = 0;
        for (int liczba : tablica) {
            if (liczba < min) {
                min = liczba;
            }
            if (liczba > maxTablicy) {
                maxTablicy = liczba;
            }
            suma += liczba;
        }
        System.out.println("Najmniejszy element: " + min);
        System.out.println("Największy element: " + maxTablicy);
        double srednia = (double) suma / tablica.length;
        System.out.println("Średnia arytmetyczna: " + srednia);
        int mniejszeOdSredniej = 0;
        int wiekszeOdSredniej = 0;
        for (int liczba : tablica) {
            if (liczba < srednia) {
                mniejszeOdSredniej++;
            } else if (liczba > srednia) {
                wiekszeOdSredniej++;
            }
        }
        System.out.println("Liczba elementów mniejsza od średniej: " + mniejszeOdSredniej);
        System.out.println("Liczba elementów większa od średniej: " + wiekszeOdSredniej);
        System.out.println("Tablica w odwrotnej kolejności:");
        for (int i = tablica.length - 1; i >= 0; i--) {
            System.out.print(tablica[i] + " ");
        }
        System.out.println();

        // zadanie9
        int[] tablicacalkowite = new int[20];
        System.out.println("Wylosowana tablica:");
        for (int i = 0; i < tablicacalkowite.length; i++) {
            tablicacalkowite[i] = random.nextInt(10) + 1;
            System.out.print(tablicacalkowite[i] + " ");
        }
        System.out.println();
        int[] liczniki = new int[11];
        for (int number : tablicacalkowite) {
            liczniki[number]++;
        }
        System.out.println("Częstość występowania liczb (1-10):");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Liczba " + i + " powtarza się: " + liczniki[i] + " razy");
        }
        scanner.close();
    }
}

