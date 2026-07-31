package br.com.medfutura.application.exceptions;

public class BadRequestException extends MedfuturaException {
    public BadRequestException(String message) {
        super(message);
    }
}
