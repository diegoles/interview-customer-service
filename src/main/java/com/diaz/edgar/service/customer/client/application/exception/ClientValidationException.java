/**
 *
 */
package com.diaz.edgar.service.customer.client.application.exception;

import java.util.Map;
import lombok.Getter;

/**
 * @author Edgar Diaz
 */
public class ClientValidationException extends RuntimeException {

    /**
     *
     */
    private static final long serialVersionUID = -3695322628182790250L;

    @Getter
    private Map<String, String> errors;

    public ClientValidationException(Map<String, String> errors) {
        super("Validation errors occurred.");
        this.errors = errors;
    }

    public ClientValidationException(String message) {
        super(message);
    }

    public ClientValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
