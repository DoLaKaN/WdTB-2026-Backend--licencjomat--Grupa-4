package pl.wsb.licencjomat.sales.application;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(Long id) {
        super("Klient o ID " + id + " nie istnieje.");
    }
}
