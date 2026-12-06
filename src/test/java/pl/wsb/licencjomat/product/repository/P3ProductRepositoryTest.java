package pl.wsb.licencjomat.product.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3ProductRepositoryTest {

    @Autowired
    private ProductRepository products;

    @Test
    @DisplayName("P3 Liczba sprzedanych licencji i przychód według produktu")
    void summarizesSalesByProduct() {
        List<ProductSalesSummary> rows = products.salesSummary();

        assertThat(rows).extracting(ProductSalesSummary::getProductName)
                .containsExactly("Antywirus", "Magazynex", "Pakiet Biurowy");
        assertThat(rows).extracting(ProductSalesSummary::getSalesCount)
                .containsExactly(2L, 2L, 1L);

        assertThat(rows.get(0).getRevenue())
                .isEqualByComparingTo(new BigDecimal("400.00"));
        assertThat(rows.get(1).getRevenue())
                .isEqualByComparingTo(new BigDecimal("1000.00"));
        assertThat(rows.get(2).getRevenue())
                .isEqualByComparingTo(new BigDecimal("1000.00"));
    }
}
