package pl.wsb.licencjomat.sales.application;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Produkt o ID " + id + " nie istnieje.");
    }
}
