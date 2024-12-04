package br.com.skilslmanager.springapi.core.exceptions;

public class JwtServiceException extends RuntimeException {
    public JwtServiceException(String message) {
        super(message);
    }
}
