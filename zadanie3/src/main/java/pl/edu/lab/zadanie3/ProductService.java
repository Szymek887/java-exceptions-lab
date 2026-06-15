package pl.edu.lab.zadanie3;

/**
 * ============================================================
 *  ZADANIE 3 – Custom Exception + Exception Chaining
 *  Plik 2/2: ProductService
 * ============================================================
 *
 * Uzupełnij metodę getProduct() zgodnie z instrukcją w komentarzach.
 *
 * Po poprawnym uzupełnieniu main() powinien wydrukować:
 *
 *   [OK]  Znaleziono: Produkt-ABC
 *   [ERR] Product not found: 999  |  productId=999  |  cause=null
 *   [ERR] Product not found: X123  |  productId=X123  |  cause=java.lang.RuntimeException: DB timeout
 *   [ERR] Product not found: null  |  productId=null  |  cause=java.lang.NullPointerException: id is null
 *
 * Zwróć uwagę, że w przypadkach X123 i null widać cause –
 * to efekt poprawnego Exception Chaining!
 */
public class ProductService {

    /**
     * Symuluje zapytanie do bazy danych.
     * NIE ZMIENIAJ tej metody.
     */
    private String queryDatabase(String id) {
        if (id == null)           throw new NullPointerException("id is null");
        if (id.startsWith("X"))   throw new RuntimeException("DB timeout");
        if (id.equals("999"))     return null;
        return "Produkt-" + id;
    }

    /**
     * Zwraca produkt o podanym id.
     *
     * TODO: Uzupełnij implementację zgodnie z poniższymi wymaganiami:
     *
     *  1. Wywołaj queryDatabase(productId)
     *
     *  2. Jeśli wynik jest null:
     *       rzuć new ProductNotFoundException(productId, "Product not found: " + productId)
     *       (konstruktor BEZ cause – produkt po prostu nie istnieje)
     *
     *  3. Jeśli queryDatabase() rzuci dowolny RuntimeException:
     *       opakuj go w ProductNotFoundException używając konstruktora Z cause
     *       (exception chaining – zachowaj oryginalny wyjątek!)
     *       komunikat: "Product not found: " + productId
     *
     *  4. Jeśli wszystko OK – zwróć wynik
     */
    public String getProduct(String productId) {
        // TODO
        return null;
    }

    // ----------------------------------------------------------
    // main – NIE ZMIENIAJ
    // ----------------------------------------------------------
    public static void main(String[] args) {
        ProductService svc = new ProductService();

        // Scenariusz 1: produkt istnieje
        try {
            System.out.println("[OK]  Znaleziono: " + svc.getProduct("ABC"));
        } catch (ProductNotFoundException e) {
            System.out.println("[ERR] " + e.getMessage()
                    + "  |  productId=" + e.getProductId()
                    + "  |  cause=" + e.getCause());
        }

        // Scenariusz 2: produkt nie istnieje (null z bazy)
        try {
            svc.getProduct("999");
        } catch (ProductNotFoundException e) {
            System.out.println("[ERR] " + e.getMessage()
                    + "  |  productId=" + e.getProductId()
                    + "  |  cause=" + e.getCause());
        }

        // Scenariusz 3: błąd bazy danych (RuntimeException)
        try {
            svc.getProduct("X123");
        } catch (ProductNotFoundException e) {
            System.out.println("[ERR] " + e.getMessage()
                    + "  |  productId=" + e.getProductId()
                    + "  |  cause=" + e.getCause());
        }

        // Scenariusz 4: null jako id (NullPointerException z bazy)
        try {
            svc.getProduct(null);
        } catch (ProductNotFoundException e) {
            System.out.println("[ERR] " + e.getMessage()
                    + "  |  productId=" + e.getProductId()
                    + "  |  cause=" + e.getCause());
        }
    }
}