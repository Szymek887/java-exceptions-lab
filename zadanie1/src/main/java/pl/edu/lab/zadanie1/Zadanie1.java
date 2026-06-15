package pl.edu.lab.zadanie1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;

/**
 * ============================================================
 *  ZADANIE 1 – Uzupełnij obsługę wyjątków
 * ============================================================
 *
 * Poniższy kod nie kompiluje się lub zachowuje się niepoprawnie.
 * Uzupełnij wszystkie miejsca oznaczone komentarzem  // TODO
 * lub symbolem  /* ??? *\/
 *
 * Nie zmieniaj nic poza miejscami TODO.
 *
 * Po poprawnym uzupełnieniu metoda main() powinna wydrukować:
 *
 *   [1a] odczytano: Hello, Java!
 *   [1b] Niepoprawna liczba: abc
 *   [1b] Dzielenie przez zero!
 *   [1b] Wynik: 2
 *   [1c] Złapano: IO error
 *   [1c] Złapano: SQL error
 */
public class Zadanie1 {

    // ----------------------------------------------------------
    // 1a) readFile() korzysta z Files.readString(), która może
    //     rzucić IOException – to checked exception.
    //     Kompilator wymaga, żeby metoda to zadeklarowała.
    //
    //     Uzupełnij sygnaturę metody.
    // ----------------------------------------------------------
    public static String readFile(String path) /* ??? */ {
        return Files.readString(Path.of(path));
    }

    // ----------------------------------------------------------
    // 1b) parseAndPrint() ma trzy scenariusze:
    //       - text nie jest liczbą  → NumberFormatException
    //       - text == "0"           → ArithmeticException (/ 0)
    //       - poprawna liczba > 0   → drukuje wynik
    //
    //     Uzupełnij oba bloki catch odpowiednimi typami wyjątków.
    // ----------------------------------------------------------
    public static void parseAndPrint(String text) {
        try {
            int number = Integer.parseInt(text);
            System.out.println("[1b] Wynik: " + (10 / number));
        } /* ??? */ {
            System.out.println("[1b] Niepoprawna liczba: " + text);
        } /* ??? */ {
            System.out.println("[1b] Dzielenie przez zero!");
        }
    }

    // ----------------------------------------------------------
    // 1c) multiCatch() rzuca IOException lub SQLException.
    //
    //     Uzupełnij:
    //       1. Sygnaturę metody (throws …)
    //       2. Pojedynczy blok catch obsługujący oba typy naraz
    //          (multi-catch, Java 7+)
    // ----------------------------------------------------------
    public static void multiCatch(boolean throwIO) /* ??? */ {
        if (throwIO) {
            throw new IOException("IO error");
        } else {
            throw new SQLException("SQL error");
        }
    }

    // ----------------------------------------------------------
    // main – NIE ZMIENIAJ tej metody
    // ----------------------------------------------------------
    public static void main(String[] args) {
        // 1a – tworzymy plik tymczasowy, żeby readFile() miała co czytać
        try {
            Path tmp = Files.createTempFile("zadanie1", ".txt");
            Files.writeString(tmp, "Hello, Java!");
            System.out.println("[1a] odczytano: " + readFile(tmp.toString()));
            Files.deleteIfExists(tmp);
        } catch (IOException e) {
            System.err.println("Błąd tworzenia pliku tymczasowego: " + e.getMessage());
        }

        // 1b
        parseAndPrint("abc");
        parseAndPrint("0");
        parseAndPrint("5");

        // 1c
        try {
            multiCatch(true);
        } /* ??? – złap IOException | SQLException */ {
            System.out.println("[1c] Złapano: " + e.getMessage());
        }
        try {
            multiCatch(false);
        } /* ??? – ten sam typ bloku catch */ {
            System.out.println("[1c] Złapano: " + e.getMessage());
        }
    }
}