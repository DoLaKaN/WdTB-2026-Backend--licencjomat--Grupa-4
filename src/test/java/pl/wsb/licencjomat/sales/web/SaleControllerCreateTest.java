package pl.wsb.licencjomat.sales.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class SaleControllerCreateTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void createsPendingSale() throws Exception {
        mvc.perform(post("/api/sales").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customerId\":1,\"productId\":2}"))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.status").value("PENDING"))
                .andExpect(jsonPath("$.licenseKey").doesNotExist());
    }

    @Test
    void missingProductIdReturns400() throws Exception {
        mvc.perform(post("/api/sales").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customerId\":1}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void unknownCustomerReturns404() throws Exception {
        mvc.perform(post("/api/sales").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customerId\":999,\"productId\":2}"))
                .andExpect(status().isNotFound());
    }
}