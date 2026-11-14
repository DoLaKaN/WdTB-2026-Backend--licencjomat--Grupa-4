package pl.wsb.licencjomat.sales.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import pl.wsb.licencjomat.LicencjomatApplication;
import pl.wsb.licencjomat.customer.entity.Customer;
import pl.wsb.licencjomat.product.entity.Product;
import pl.wsb.licencjomat.sales.entity.Sale;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class SaleRepositoryTest {

    private static ConfigurableApplicationContext context;

    @BeforeAll
    static void startApplicationWithCleanDatabase() {
        context = new SpringApplicationBuilder(LicencjomatApplication.class)
                .web(WebApplicationType.NONE)
                .run("--spring.datasource.url=jdbc:h2:mem:sale-repository-test;DATABASE_TO_LOWER=TRUE",
                        "--spring.jpa.hibernate.ddl-auto=create-drop",
                        "--spring.h2.console.enabled=false",
                        "--spring.jpa.show-sql=false",
                        "--spring.main.banner-mode=off",
                        "--logging.level.root=WARN");
    }

    @AfterAll
    static void closeApplication() {
        if (context != null) {
            context.close();
        }
    }

    @Test
    void findsOnlyPurchasesOfCustomerWithGivenTaxNumber() {
        var transaction = new TransactionTemplate(context.getBean(PlatformTransactionManager.class));
        transaction.executeWithoutResult(status -> {
            SaleRepository repository = context.getBean(SaleRepository.class);
            List<Sale> sales = repository.findByCustomer_TaxNumber("1234563218");

            assertThat(sales).extracting(Sale::getLicenseKey)
                    .containsExactlyInAnyOrder("DEMO-ANTYWIRUS-2026-001", "DEMO-MAGAZYNEX-2026-004");
            assertThat(sales).extracting(sale -> sale.getProduct().getName())
                    .containsExactlyInAnyOrder("Antywirus", "Magazynex");
            assertThat(repository.findByCustomer_TaxNumber("0000000000")).isEmpty();
        });
    }

    @Test
    void loadsCustomerAccountAndPurchaseHistoryLazily() {
        EntityManagerFactory factory = context.getBean(EntityManagerFactory.class);
        try (EntityManager entityManager = factory.createEntityManager()) {
            Customer customer = entityManager.createQuery(
                            "select c from Customer c where c.taxNumber = :taxNumber", Customer.class)
                    .setParameter("taxNumber", "1234563218")
                    .getSingleResult();
            var persistence = factory.getPersistenceUnitUtil();

            assertThat(persistence.isLoaded(customer, "account")).isFalse();
            assertThat(persistence.isLoaded(customer, "sales")).isFalse();
            assertThat(customer.getAccount().getEmail()).isEqualTo("s736503@student.wroclaw.merito.pl");
            assertThat(customer.getSales()).extracting(Sale::getLicenseKey)
                    .containsExactlyInAnyOrder("DEMO-ANTYWIRUS-2026-001", "DEMO-MAGAZYNEX-2026-004");
        }
    }

    @Test
    void savesPurchaseForCustomerLoadedAsLazyReference() {
        EntityManagerFactory factory = context.getBean(EntityManagerFactory.class);
        try (EntityManager entityManager = factory.createEntityManager()) {
            var transaction = entityManager.getTransaction();
            transaction.begin();
            try {
                Customer customer = entityManager.getReference(Customer.class, 1L);
                Product product = entityManager.getReference(Product.class, 1L);
                Sale sale = new Sale(customer, product, LocalDate.of(2026, 11, 14),
                        "TEST-ANTYWIRUS-NEW", LocalDate.of(2027, 11, 14), new BigDecimal("200.00"));

                assertThat(customer.getSales()).contains(sale);
                entityManager.persist(sale);
                entityManager.flush();
                Long saleId = sale.getId();
                entityManager.clear();

                Sale saved = entityManager.find(Sale.class, saleId);
                assertThat(saved.getCustomer().getTaxNumber()).isEqualTo("1234563218");
                assertThat(saved.getProduct().getName()).isEqualTo("Antywirus");
            } finally {
                transaction.rollback();
            }
        }
    }
}
