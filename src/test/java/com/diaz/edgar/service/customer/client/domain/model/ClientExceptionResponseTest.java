/**
 *
 */
package com.diaz.edgar.service.customer.client.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

/**
 * @author Edgar Diaz
 */
class ClientExceptionResponseTest {

    @Test
    void testClientExceptionResponseBuilder() {
        LocalDateTime now = LocalDateTime.now();
        String message = "Test message";
        String detail = "Test detail";
        Map<String, String> details = new HashMap<>();
        details.put("key1", "value1");
        details.put("key2", "value2");

        ClientExceptionResponse response = ClientExceptionResponse.builder().date(now).message(message)
            .detail(detail).details(details).build();

        assertNotNull(response);
        assertEquals(now, response.getDate());
        assertEquals(message, response.getMessage());
        assertEquals(detail, response.getDetail());
        assertEquals(details, response.getDetails());
    }

    @Test
    void testAllArgsConstructor() {
        LocalDateTime now = LocalDateTime.now();
        String message = "Test message";
        String detail = "Test detail";
        Map<String, String> details = new HashMap<>();
        details.put("key1", "value1");
        details.put("key2", "value2");

        ClientExceptionResponse response = new ClientExceptionResponse(now, message, detail, details);

        assertNotNull(response);
        assertEquals(now, response.getDate());
        assertEquals(message, response.getMessage());
        assertEquals(detail, response.getDetail());
        assertEquals(details, response.getDetails());
    }
}
