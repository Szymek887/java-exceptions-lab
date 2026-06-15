package pl.edu.lab.zadanie6;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * ============================================================
 *  ZADANIE 6 – Znajdź i napraw antywzorce
 * ============================================================
 *
 * Poniższy kod kompiluje się i działa – ale zawiera SZEŚĆ antywzorców
 * w obsłudze wyjątków.
 *
 * TWOJE ZADANIE:
 *  1. Znajdź wszystkie 6 antywzorców (oznaczone komentarzami [AW?])
 *  2. Wpisz nazwę każdego w tabeli TODO_TABELA na dole pliku
 *  3. Napisz poprawioną wersję w klasie Fixed (na końcu pliku)
 *
 * Nazwy antywzorców (do wyboru, możliwe powtórzenia):
 *  - Pokemon Exception Handling   (łapanie zbyt ogólnego wyjątku)
 *  - Swallowing / Ignoring        (połykanie wyjątku bez reakcji)
 *  - Log and Rethrow              (logowanie + ponowne rzucenie = podwójny log)
 *  - Exception as Control Flow    (używanie wyjątku zamiast warunku)
 *  - Losing the Cause             (gubienie oryginalnego wyjątku przy opakowywaniu)
 *  - Logging Without Stack Trace  (logowanie bez przekazania Throwable)
 */
public class Zadanie6 {

    private static final Logger log = Logger.getLogger(Zadanie6.class.getName());

    // ----------------------------------------------------------
    // Metoda 1
    // ----------------------------------------------------------
    public static int divide(String a, String b) {
        try {
            int x = Integer.parseInt(a);
            int y = Integer.parseInt(b);
            return x / y;
        } catch (Exception e) {            // [AW1] – jaki to antywzorzec?
            // nic nie robimy               // [AW2] – jaki to antywzorzec?
        }
        return -1;
    }

    // ----------------------------------------------------------
    // Metoda 2
    // ----------------------------------------------------------
    public static String loadConfig(String path) {
        try {
            return Files.readString(Path.of(path));
        } catch (IOException e) {
            log.severe("Błąd wczytywania: " + e);   // [AW3] – jaki to antywzorzec?
            throw new RuntimeException(e.getMessage()); // [AW4] – jaki to antywzorzec?
        }
    }

    // ----------------------------------------------------------
    // Metoda 3
    // ----------------------------------------------------------
    public static boolean isNumber(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) { // [AW5] – jaki to antywzorzec?
            return false;
        }
    }

    // ----------------------------------------------------------
    // Metoda 4
    // ----------------------------------------------------------
    public static void riskyOp() {
        try {
            if (Math.random() > 0.5) {
                throw new IllegalStateException("losowy problem");
            }
            System.out.println("riskyOp: sukces");
        } catch (IllegalStateException e) {
            log.warning("Błąd: " + e.getMessage()); // [AW6] – jaki to antywzorzec?
            throw e;
        }
    }

    // ----------------------------------------------------------
    // main – możesz uruchomić, żeby zobaczyć jak kod się zachowuje
    // ----------------------------------------------------------
    public static void main(String[] args) {
        System.out.println("divide(\"10\", \"abc\") = " + divide("10", "abc")); // zwróci -1, ale dlaczego?
        System.out.println("isNumber(\"42\")  = " + isNumber("42"));
        System.out.println("isNumber(\"abc\") = " + isNumber("abc"));
    }


    /*
     * ============================================================
     * TODO_TABELA – uzupełnij tabelę po analizie kodu powyżej
     * ============================================================
     *
     *  Nr | Linia | Nazwa antywzorca               | Krótkie wyjaśnienie
     * ----|-------|-------------------------------|-----------------------------
     *  1  |  ???  | ???                           | ???
     *  2  |  ???  | ???                           | ???
     *  3  |  ???  | ???                           | ???
     *  4  |  ???  | ???                           | ???
     *  5  |  ???  | ???                           | ???
     *  6  |  ???  | ???                           | ???
     */
}


/**
 * TODO: Napisz poprawioną wersję wszystkich czterech metod.
 *
 * Wskazówki:
 *  - divide()     → łap konkretne wyjątki; jeśli błąd – zwróć Optional lub rzuć
 *  - loadConfig() → loguj z Throwable; opakowuj z cause
 *  - isNumber()   → użyj wyrażenia regularnego lub innej metody bez wyjątku
 *  - riskyOp()    → albo loguj, albo rzucaj – nie obie naraz
 */
class Fixed {

    private static final Logger log = Logger.getLogger(Fixed.class.getName());

    public static int divide(String a, String b) {
        // TODO
        return 0;
    }

    public static String loadConfig(String path) throws IOException {
        // TODO
        return null;
    }

    public static boolean isNumber(String s) {
        // TODO
        return false;
    }

    public static void riskyOp() {
        // TODO
    }
}