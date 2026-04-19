package rarlog.me.kitchen.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import rarlog.me.kitchen.controller.exception.FoodItemNotFoundException;
import rarlog.me.kitchen.controller.exception.MalformedOrderException;
import rarlog.me.kitchen.controller.exception.OrderIdNotFoundException;

@RestControllerAdvice
public class MessageControllerAdvice {

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(FoodItemNotFoundException.class)
    public ResponseEntity<String> handleFoodItemNotFoundException(RuntimeException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MalformedOrderException.class)
    public ResponseEntity<String> handleMalformedOrderException(RuntimeException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(OrderIdNotFoundException.class)
    public ResponseEntity<String> handleOrderIdNotFoundException(RuntimeException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
}
