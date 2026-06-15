package pl.edu.lab.zadanie4;

import java.util.List;

/**
 * ============================================================
 *  ZADANIE 4 – Analiza i naprawa stack trace
 * ============================================================
 *
 * KROK 1 – Uruchom program w obecnym stanie.
 *           Zobaczysz wyjątek w konsoli IntelliJ.
 *
 * KROK 2 – Przeczytaj stack trace i odpowiedz na pytania poniżej
 *           (wpisz odpowiedzi w komentarzu TODO_ANALIZA).
 *
 * KROK 3 – Napraw metodę processUsers() tak, żeby:
 *           a) program nie crashował
 *           b) użytkownicy z brakującymi danymi były pomijane z komunikatem
 *           c) pozostałe wpisy były nadal przetwarzane
 *
 * Oczekiwany wynik po naprawie:
 *
 *   Witaj, Administratorze ANNA
 *   [POMINIĘTO] Bartek – brakujące role: Cannot invoke "java.util.List.contains(…)" …
 *   [POMINIĘTO] (brak imienia) – brakujące imię lub role
 *   Witaj, Karol
 */
public class Zadanie4 {

    record User(String name, List<String> roles) {}

    // NIE ZMIENIAJ – NIE ZMIENIAJ – NIE ZMIENIAJ
    public static boolean isAdmin(User user) {
        return user.roles().contains("ADMIN");
    }

    // NIE ZMIENIAJ – NIE ZMIENIAJ – NIE ZMIENIAJ
    public static String greet(User user) {
        if (isAdmin(user)) {
            return "Witaj, Administratorze " + user.name().toUpperCase();
        }
        return "Witaj, " + user.name();
    }

    /**
     * TODO: Napraw tę metodę.
     *
     * Aktualna implementacja crashuje przy użytkowniku z null roles lub null name.
     * Po naprawie powinna:
     *  - złapać NullPointerException dla każdego użytkownika osobno
     *  - wydrukować komunikat "[POMINIĘTO] <name> – ..." dla problematycznych wpisów
     *  - kontynuować pętlę dla pozostałych użytkowników
     *
     * Wskazówka: w której warstwie najlepiej złapać wyjątek –
     *            w isAdmin(), greet(), czy processUsers()?
     *            Dlaczego właśnie tam?
     */
    public static void processUsers(List<User> users) {
        for (User user : users) {
            System.out.println(greet(user)); // tu może się wywrócić – dlaczego?
        }
    }

    /*
     * ============================================================
     * TODO_ANALIZA – odpowiedz na pytania po uruchomieniu programu
     * ============================================================
     *
     * 1. Jaki typ wyjątku się pojawił?
     *    Odpowiedź: ???
     *
     * 2. W której metodzie i linii kodu faktycznie wystąpił błąd
     *    (pierwsza linia stack trace z Zadanie4.java)?
     *    Odpowiedź: ???
     *
     * 3. Jaka operacja spowodowała wyjątek (co było null)?
     *    Odpowiedź: ???
     *
     * 4. Czy NullPointerException to checked czy unchecked exception?
     *    Odpowiedź: ???
     *
     * 5. Gdybyś miał użyć debuggera IntelliJ – gdzie postawiłbyś
     *    breakpoint, żeby zatrzymać się tuż przed wywołaniem błędnej linii?
     *    Odpowiedź: ???
     */

    // NIE ZMIENIAJ
    public static void main(String[] args) {
        List<User> users = List.of(
            new User("Anna",   List.of("USER", "ADMIN")),
            new User("Bartek", null),            // roles == null  → błąd
            new User(null,     List.of("USER")), // name  == null  → błąd
            new User("Karol",  List.of("USER"))
        );
        processUsers(users);
    }
}