/**
 *
 */
package com.diaz.edgar.service.customer.client.application.exception;

/**
 * @author Edgar Diaz
 */
public class ClientNotFoundException extends RuntimeException {

    /**
     *
     */
    private static final long serialVersionUID = -3695322628182790250L;

    public ClientNotFoundException(String message) {
        super(message);
    }

    public ClientNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
