package io.github.parkwoong.example;

import static io.github.parkwoong.example.filter.TransactionIdFilter.TRANSACTION_ID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class BodyFilterTest {
    @Autowired MockMvc mvc;

    @Test
    void requestBodyReachesControllerAndResponseReachesClient() throws Exception {
        org.springframework.test.web.servlet.MvcResult result =
                mvc.perform(post("/echo").contentType("text/plain").content("sample body"))
                .andExpect(status().isOk())
                .andExpect(content().string("sample body"))
                .andReturn();
        String transactionId = (String) result.getRequest().getAttribute(TRANSACTION_ID);
        assertNotNull(transactionId);
        assertTrue(transactionId.matches("[0-9a-f-]{36}"));
    }

    @Test
    void preservesProvidedTransactionId() throws Exception {
        org.springframework.test.web.servlet.MvcResult result =
                mvc.perform(post("/echo").header(TRANSACTION_ID, "client-123")
                                .contentType("text/plain").content("sample body"))
                        .andExpect(status().isOk())
                        .andExpect(content().string("sample body"))
                        .andReturn();
        assertEquals("client-123", result.getRequest().getAttribute(TRANSACTION_ID));
    }
}
