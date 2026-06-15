package pl.edu.lab.zadanie5;

/**
 * ============================================================
 *  ZADANIE 5 – BankAccount: hierarchia wyjątków od zera
 *  Plik 3/3: Main – NIE ZMIENIAJ tego pliku
 * ============================================================
 *
 * Uruchom tę klasę, żeby przetestować swoją implementację.
 * Oczekiwany wynik w konsoli:
 *
 *   [transfer OK] Alice: 700.00, Bob: 500.00
 *   [zablokowane] Konto właściciela 'Alice' jest zablokowane
 *   [brak środków] Niewystarczające środki: potrzeba 9999.0, dostępne: 500.0
 *   [saldo końcowe] Alice: 700.00, Bob: 500.00
 */
public class Main {

    public static void main(String[] args) {
        BankAccount alice = new BankAccount("Alice", 1000.0);
        BankAccount bob   = new BankAccount("Bob",   200.0);

        // Scenariusz 1: poprawny przelew
        try {
            BankAccount.transfer(alice, bob, 300.0);
            System.out.printf("[transfer OK] Alice: %.2f, Bob: %.2f%n",
                    alice.getBalance(), bob.getBalance());
        } catch (BankException e) {
            System.out.println("[NIEOCZEKIWANY BŁĄD] " + e.getMessage());
        }

        // Scenariusz 2: zablokowane konto
        alice.setBlocked(true);
        try {
            BankAccount.transfer(alice, bob, 100.0);
        } catch (AccountBlockedException e) {
            System.out.println("[zablokowane] " + e.getMessage());
        } catch (BankException e) {
            System.out.println("[NIEOCZEKIWANY BŁĄD] " + e.getMessage());
        }

        // Scenariusz 3: za mało środków (bob próbuje przelać 9999)
        try {
            BankAccount.transfer(bob, alice, 9999.0);
        } catch (InsufficientFundsException e) {
            System.out.printf("[brak środków] Niewystarczające środki: potrzeba %.1f, dostępne: %.1f%n",
                    e.getAmount(), e.getBalance());
        } catch (BankException e) {
            System.out.println("[NIEOCZEKIWANY BŁĄD] " + e.getMessage());
        }

        // Saldo końcowe powinno być niezmienione względem scenariusza 1
        System.out.printf("[saldo końcowe] Alice: %.2f, Bob: %.2f%n",
                alice.getBalance(), bob.getBalance());
    }
}