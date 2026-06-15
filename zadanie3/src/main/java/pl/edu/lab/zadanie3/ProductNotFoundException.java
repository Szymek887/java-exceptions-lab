package pl.edu.lab.zadanie3;

/**
 * ============================================================
 *  ZADANIE 3 – Custom Exception + Exception Chaining
 *  Plik 1/2: ProductNotFoundException
 * ============================================================
 *
 * Stwórz klasę wyjątku ProductNotFoundException.
 *
 * Wymagania:
 *  1. Dziedziczy po RuntimeException (unchecked)
 *  2. Posiada prywatne pole:  final String productId
 *  3. Konstruktor A:  (String productId, String message)
 *       – gdy produkt nie istnieje (nie ma cause)
 *  4. Konstruktor B:  (String productId, String message, Throwable cause)
 *       – gdy opakowujemy inny wyjątek (exception chaining!)
 *  5. Getter:  getProductId()
 *
 * Dlaczego RuntimeException, a nie Exception?
 *   Błąd "nie znaleziono produktu" to sytuacja, której caller
 *   zazwyczaj nie może sensownie obsłużyć w miejscu wywołania –
 *   nie jest to zewnętrzny zasób (plik, sieć), lecz logika domenowa.
 */
public class ProductNotFoundException extends RuntimeException {

    // TODO: dodaj pole productId

    // TODO: Konstruktor A – bez cause
    // public ProductNotFoundException(String productId, String message) { ... }

    // TODO: Konstruktor B – z cause (exception chaining)
    // public ProductNotFoundException(String productId, String message, Throwable cause) { ... }

    // TODO: getter
    // public String getProductId() { ... }
}