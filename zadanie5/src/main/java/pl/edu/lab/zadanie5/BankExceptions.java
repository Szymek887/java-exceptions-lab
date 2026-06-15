package pl.edu.lab.zadanie5;

/**
 * ============================================================
 *  ZADANIE 5 – BankAccount: hierarchia wyjątków od zera
 *  Plik 1/3: wyjątki
 * ============================================================
 *
 * Zdefiniuj hierarchię wyjątków dla systemu bankowego.
 *
 *  BankException                    – klasa bazowa (unchecked)
 *    ├── InsufficientFundsException  – brak środków na koncie
 *    └── AccountBlockedException     – konto jest zablokowane
 *
 * ── BankException ────────────────────────────────────────────
 * Dziedziczy po: RuntimeException
 * Konstruktor:   (String message)
 *
 * ── InsufficientFundsException ───────────────────────────────
 * Dziedziczy po: BankException
 * Pola:
 *   double amount   – kwota, której brakuje
 *   double balance  – aktualne saldo
 * Konstruktor:   (double amount, double balance)
 *   komunikat:  "Niewystarczające środki: potrzeba " + amount + ", dostępne: " + balance
 * Gettery:       getAmount(), getBalance()
 *
 * ── AccountBlockedException ──────────────────────────────────
 * Dziedziczy po: BankException
 * Konstruktor:   (String owner)
 *   komunikat:  "Konto właściciela '" + owner + "' jest zablokowane"
 */

// TODO: zdefiniuj klasę BankException

// TODO: zdefiniuj klasę InsufficientFundsException

// TODO: zdefiniuj klasę AccountBlockedException