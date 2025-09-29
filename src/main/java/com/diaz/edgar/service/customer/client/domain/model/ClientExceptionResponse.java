/**
 *
 */
package com.diaz.edgar.service.customer.client.domain.model;

import java.time.LocalDateTime;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

/**
 * @author Edgar Diaz
 */
@AllArgsConstructor
@Getter
@SuperBuilder
public class ClientExceptionResponse {

    private LocalDateTime date;
    private String message;
    private String detail;
    private Map<String, String> details;
}
