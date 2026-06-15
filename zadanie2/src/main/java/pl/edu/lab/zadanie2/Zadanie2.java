package pl.edu.lab.zadanie2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * ============================================================
 *  ZADANIE 2 – try-with-resources i Suppressed Exceptions
 * ============================================================
 *
 * CZĘŚĆ A – Refaktoryzacja
 * ------------------------
 * Metoda readLineLegacy() używa starego stylu z finally.
 * Napisz jej odpowiednik readLineModern() używając try-with-resources.
 * Wynik obu metod powinien być identyczny.
 *
 * CZĘŚĆ B – Pytanie teoretyczne
 * ------------------------------
 * Co się dzieje, gdy JEDNOCZEŚNIE:
 *   - readLine() rzuci IOException  (wyjątek w bloku try)
 *   - close()    rzuci IOException  (wyjątek przy zamykaniu zasobu)
 *
 * Odpowiedz w komentarzu przy TODO_B poniżej.
 * Wskazówka: jak zachowuje się finally w starym stylu,
 *             a jak try-with-resources?
 *
 * CZĘŚĆ C – Własny AutoCloseable (bonus)
 * ----------------------------------------
 * Klasa LoggedResource symuluje zasób, który loguje otwarcie i zamknięcie.
 * Uzupełnij metodę demonstrateOrder() tak, by otworzyć DWA zasoby
 * w jednym try-with-resources i pokazać kolejność zamykania.
 *
 * Po poprawnym uzupełnieniu main() powinien wydrukować m.in.:
 *
 *   [A] Linia z pliku: Hello from file
 *   [A] Obie metody zwróciły ten sam wynik: true
 *   [C] Otwarto: Zasób-1
 *   [C] Otwarto: Zasób-2
 *   [C] Zamknięto: Zasób-2
 *   [C] Zamknięto: Zasób-1
 */
public class Zadanie2 {

    // ----------------------------------------------------------
    // CZĘŚĆ A – NIE ZMIENIAJ tej metody (wzorzec do refaktoryzacji)
    // ----------------------------------------------------------
    public static String readLineLegacy(String path) throws IOException {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(path));
            return reader.readLine();
        } finally {
            if (reader != null) {
                reader.close();
            }
        }
    }

    // ----------------------------------------------------------
    // CZĘŚĆ A – TODO: przepisz tę metodę używając try-with-resources
    //
    // Wymagania:
    //   - użyj try (BufferedReader r = ...) { ... }
    //   - zachowaj tę samą sygnaturę (throws IOException)
    //   - ciało metody powinno być krótsze niż legacy
    // ----------------------------------------------------------
    public static String readLineModern(String path) throws IOException {
        // TODO
        return null; // zastąp tę linię poprawną implementacją
    }

    // ----------------------------------------------------------
    // CZĘŚĆ B – odpowiedz na pytanie w komentarzu poniżej
    // ----------------------------------------------------------
    /*
     * TODO_B:
     *
     * STARY STYL (finally):
     * Gdy readLine() rzuca wyjątek, a close() w finally TEŻ rzuca wyjątek,
     * to co się dzieje z oryginalnym wyjątkiem z readLine()?
     * Odpowiedź: ???
     *
     * try-with-resources:
     * Gdy readLine() rzuca wyjątek, a close() TEŻ rzuca wyjątek,
     * to który wyjątek "wygrywa" i jak można dostać się do drugiego?
     * Odpowiedź: ???
     *
     * Jak w kodzie uzyskać dostęp do Suppressed Exceptions?
     * Odpowiedź: ???
     */

    // ----------------------------------------------------------
    // CZĘŚĆ C – własny AutoCloseable
    // ----------------------------------------------------------
    static class LoggedResource implements AutoCloseable {
        private final String name;

        public LoggedResource(String name) {
            this.name = name;
            System.out.println("[C] Otwarto: " + name);
        }

        public void use() {
            System.out.println("[C] Używam: " + name);
        }

        @Override
        public void close() {
            System.out.println("[C] Zamknięto: " + name);
        }
    }

    // ----------------------------------------------------------
    // TODO C: Uzupełnij tę metodę.
    //
    // Otwórz DWA zasoby LoggedResource("Zasób-1") i LoggedResource("Zasób-2")
    // w JEDNYM bloku try-with-resources (oba w nawiasach try).
    // Wywołaj use() na każdym z nich.
    //
    // Zwróć uwagę na kolejność zamykania w konsoli – czy jest odwrotna
    // do kolejności otwierania? Tak właśnie działa try-with-resources.
    // ----------------------------------------------------------
    public static void demonstrateOrder() {
        // TODO
    }

    // ----------------------------------------------------------
    // main – NIE ZMIENIAJ
    // ----------------------------------------------------------
    public static void main(String[] args) throws IOException {
        // Tworzymy plik tymczasowy
        Path tmp = Files.createTempFile("zadanie2", ".txt");
        Files.writeString(tmp, "Hello from file");
        String path = tmp.toString();

        // Część A
        String legacy = readLineLegacy(path);
        String modern = readLineModern(path);
        System.out.println("[A] Linia z pliku: " + legacy);
        System.out.println("[A] Obie metody zwróciły ten sam wynik: " + legacy.equals(modern));

        Files.deleteIfExists(tmp);

        // Część C
        System.out.println("--- Kolejność zamykania zasobów ---");
        demonstrateOrder();
    }
}