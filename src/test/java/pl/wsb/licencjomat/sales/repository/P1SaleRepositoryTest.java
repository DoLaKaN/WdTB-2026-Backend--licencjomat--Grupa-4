package pl.wsb.licencjomat.sales.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.licencjomat.sales.entity.Sale;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1SaleRepositoryTest {

    @Autowired
    private SaleRepository sales;

    @Test
    @DisplayName("P1 Licencje klienta o podanym NIP-ie od najnowszego zakupu")
    void findsCustomerSalesFromNewest() {
        List<Sale> found = sales.findByCustomer_TaxNumberOrderByPurchasedOnDesc("1234563218");

        assertThat(found).extracting(Sale::getLicenseKey)
                .containsExactly(
                        "DEMO-MAGAZYNEX-2026-004",
                        "DEMO-ANTYWIRUS-2026-001"
                );
    }
}
