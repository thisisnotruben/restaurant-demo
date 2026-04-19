package rarlog.me.kitchen.controller.exception;

public class FoodItemNotFoundException extends RuntimeException {

    public FoodItemNotFoundException(int id) {
        super(String.format("Food Id not found: %d", id));
    }

}
