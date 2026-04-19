package rarlog.me.kitchen.controller.exception;

public class OrderIdNotFoundException extends RuntimeException {

    public OrderIdNotFoundException(int id) {
        super(String.format("Order Id not found: %d", id));
    }

}
