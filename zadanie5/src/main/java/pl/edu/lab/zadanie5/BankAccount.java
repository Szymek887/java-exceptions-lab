package pl.edu.lab.zadanie5;

/**
 * ============================================================
 *  ZADANIE 5 – BankAccount: hierarchia wyjątków od zera
 *  Plik 2/3: BankAccount
 * ============================================================
 *
 * Uzupełnij implementację klasy BankAccount.
 * Wyjątki zdefiniowałeś/aś w pliku BankExceptions.java.
 *
 * Po poprawnym uzupełnieniu main() (plik Main.java) powinien wydrukować:
 *
 *   [transfer OK] Alice: 700.00, Bob: 500.00
 *   [zablokowane] Konto właściciela 'Alice' jest zablokowane
 *   [brak środków] Niewystarczające środki: potrzeba 9999.0, dostępne: 500.0
 *   [saldo końcowe] Alice: 700.00, Bob: 500.00
 */
public class BankAccount {

    private double balance;
    private boolean blocked;
    private final String owner;

    // ----------------------------------------------------------
    // TODO: Uzupełnij konstruktor
    // ----------------------------------------------------------
    public BankAccount(String owner, double initialBalance) {
        // TODO
    }

    // ----------------------------------------------------------
    // TODO: deposit(double amount)
    //
    // Zasady:
    //  - jeśli amount <= 0: rzuć BankException("Kwota wpłaty musi być dodatnia")
    //  - jeśli konto zablokowane: rzuć AccountBlockedException(owner)
    //  - w przeciwnym razie: dodaj amount do salda
    // ----------------------------------------------------------
    public void deposit(double amount) {
        // TODO
    }

    // ----------------------------------------------------------
    // TODO: withdraw(double amount)
    //
    // Zasady:
    //  - jeśli amount <= 0: rzuć BankException("Kwota wypłaty musi być dodatnia")
    //  - jeśli konto zablokowane: rzuć AccountBlockedException(owner)
    //  - jeśli balance < amount: rzuć InsufficientFundsException(amount, balance)
    //  - w przeciwnym razie: odejmij amount od salda
    // ----------------------------------------------------------
    public void withdraw(double amount) {
        // TODO
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }

    // ----------------------------------------------------------
    // TODO: transfer(from, to, amount)
    //
    // Statyczna metoda pomocnicza.
    // Przelej amount z konta `from` na konto `to`.
    //
    // Ważne: operacja powinna być atomowa –
    //   jeśli withdraw() rzuci wyjątek, deposit() NIE powinien
    //   zostać wywołany (pieniądze nie mogą "zniknąć").
    //
    // Wskazówka: wystarczy wywołać from.withdraw() PRZED to.deposit().
    //            Jeśli withdraw rzuci wyjątek, deposit się nie wykona.
    // ----------------------------------------------------------
    public static void transfer(BankAccount from, BankAccount to, double amount) {
        // TODO
    }
}