package rarlog.me.kitchen.controller.exception;

public class MalformedOrderException extends RuntimeException {

    public MalformedOrderException(String message) {
        super(String.format("Malformed Order: %s", message));
    }
}
