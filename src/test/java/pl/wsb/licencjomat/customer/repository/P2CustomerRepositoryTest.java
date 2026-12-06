package pl.wsb.licencjomat.customer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.licencjomat.customer.entity.Customer;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customers;

    @Test
    @DisplayName("P2 Którzy klienci kupili produkt Magazynex")
    void findsCustomersWhoBoughtMagazynex() {
        assertThat(customers.customersWhoBought("Magazynex"))
                .extracting(Customer::getCompanyName)
                .containsExactlyInAnyOrder("Biuro Alfa", "Magazyn Beta");

        assertThat(customers.customersWhoBought("Nieistniejący produkt"))
                .isEmpty();
    }
}
