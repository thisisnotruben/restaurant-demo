package rarlog.me.kitchen.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.RequiredArgsConstructor;
import rarlog.me.kitchen.dto.OrderDto;
import rarlog.me.kitchen.dto.OrderReceivedDto;
import rarlog.me.kitchen.dto.OrderStatusDto;
import rarlog.me.kitchen.entity.FoodItem;
import rarlog.me.kitchen.service.CustomerOrderService;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class MessageController {

    private final CustomerOrderService customerOrderService;

    @PostMapping("/order")
    @Operation(summary = "Recieve order and start making it")
    public ResponseEntity<OrderReceivedDto> recieveOrder(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Used to fulfill order, quantity > 0 && FoodItem ID needs to exist") @RequestBody() OrderDto order) {
        return ResponseEntity.ok(customerOrderService.orderRecieved(order));
    }

    @GetMapping("/orderStatus")
    @Operation(summary = "Check on the status of an order")
    public ResponseEntity<OrderStatusDto> orderStatus(
            @Parameter(description = "Customer Order Id") @RequestParam("id") int id) {
        return ResponseEntity.ok(customerOrderService.getOrderStatus(id));
    }

    @GetMapping("/getMenu")
    @Operation(summary = "Get all food items")
    public ResponseEntity<List<FoodItem>> getFoodItems() {
        return ResponseEntity.ok(customerOrderService.getFoodItems());
    }

}
