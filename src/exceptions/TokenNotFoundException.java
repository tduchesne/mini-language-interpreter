package exceptions;

public class TokenNotFoundException extends RuntimeException {
    public TokenNotFoundException(String message) {
        super("TokenNotFoundException: " + message);
    }
}
