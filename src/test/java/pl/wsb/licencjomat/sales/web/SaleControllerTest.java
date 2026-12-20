package pl.wsb.licencjomat.sales.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.licencjomat.sales.entity.Sale;
import pl.wsb.licencjomat.sales.repository.SaleRepository;

import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:salesApi;DATABASE_TO_LOWER=TRUE")
@AutoConfigureMockMvc
@Transactional
class SaleControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private SaleRepository sales;

    @Test
    void listsSalesWithoutLicenseKeysOrRelatedEntities() throws Exception {
        mvc.perform(get("/api/sales"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(5))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].customerName").value("Biuro Alfa"))
                .andExpect(jsonPath("$[0].productName").value("Antywirus"))
                .andExpect(jsonPath("$[0].purchasedOn").value("2026-10-01"))
                .andExpect(jsonPath("$[0].expiresOn").value("2027-10-01"))
                .andExpect(jsonPath("$[0].totalPrice").value(200.00))
                .andExpect(jsonPath("$[0].status").value("PAID"))
                .andExpect(jsonPath("$[*].licenseKey").doesNotExist())
                .andExpect(jsonPath("$[*].customer").doesNotExist())
                .andExpect(jsonPath("$[*].product").doesNotExist());
    }

    @Test
    void createsPendingSaleUsingProductPriceAndValidity() throws Exception {
        LocalDate today = LocalDate.now();
        MvcResult result = mvc.perform(post("/api/sales")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"customerId": 1, "productId": 2}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.customerName").value("Biuro Alfa"))
                .andExpect(jsonPath("$.productName").value("Magazynex"))
                .andExpect(jsonPath("$.totalPrice").value(500.00))
                .andExpect(jsonPath("$.status").value("PENDING"))
                .andExpect(jsonPath("$.licenseKey").doesNotExist())
                .andReturn();

        long id = mapper.readTree(result.getResponse().getContentAsByteArray()).get("id").asLong();
        assertThat(result.getResponse().getHeader("Location")).isEqualTo("http://localhost/api/sales/" + id);
        assertThat(sales.count()).isEqualTo(6);
        Sale saved = sales.findById(id).orElseThrow();
        assertThat(saved.getPurchasedOn()).isBetween(today, LocalDate.now());
        assertThat(saved.getExpiresOn()).isEqualTo(saved.getPurchasedOn().plusDays(365));
        assertThat(UUID.fromString(saved.getLicenseKey()).version()).isEqualTo(4);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "{\"productId\": 1}",
            "{\"customerId\": 1}",
            "{\"customerId\": 0, \"productId\": 1}",
            "{\"customerId\": 1, \"productId\": -1}",
            "{"
    })
    void rejectsInvalidRequests(String body) throws Exception {
        mvc.perform(post("/api/sales").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.detail").isNotEmpty());
        assertThat(sales.count()).isEqualTo(5);
    }

    @ParameterizedTest
    @CsvSource({"999, 1, Klient", "1, 999, Produkt"})
    void reportsMissingCustomerOrProduct(long customerId, long productId, String resource) throws Exception {
        mvc.perform(post("/api/sales").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"customerId": %d, "productId": %d}
                                """.formatted(customerId, productId)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.title").value("Not Found"))
                .andExpect(jsonPath("$.detail").value(resource + " o ID 999 nie istnieje."));
        assertThat(sales.count()).isEqualTo(5);
    }
}
