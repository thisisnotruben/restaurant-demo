package rarlog.me.kitchen.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import rarlog.me.kitchen.controller.exception.FoodItemNotFoundException;
import rarlog.me.kitchen.controller.exception.MalformedOrderException;
import rarlog.me.kitchen.controller.exception.OrderIdNotFoundException;
import rarlog.me.kitchen.dto.FoodItemStatusDto;
import rarlog.me.kitchen.dto.OrderDto;
import rarlog.me.kitchen.dto.OrderItemDto;
import rarlog.me.kitchen.dto.OrderReceivedDto;
import rarlog.me.kitchen.dto.OrderStatusDto;
import rarlog.me.kitchen.entity.CustomerOrder;
import rarlog.me.kitchen.entity.FoodItem;
import rarlog.me.kitchen.entity.OrderItem;
import rarlog.me.kitchen.entity.OrderItemKey;
import rarlog.me.kitchen.entity.WorkStatus;
import rarlog.me.kitchen.kitchen.Kitchen;
import rarlog.me.kitchen.repository.CustomerOrderRepository;
import rarlog.me.kitchen.repository.FoodItemRepository;
import rarlog.me.kitchen.repository.OrderItemRepository;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class MessageController {

    private final CustomerOrderRepository customerOrderRepository;
    private final OrderItemRepository orderItemRepository;
    private final FoodItemRepository foodItemRepository;

    private final Kitchen kitchen;

    private static final Logger LOGGER = LoggerFactory.getLogger(MessageController.class);

    @PostMapping("/order")
    @Operation(summary = "Recieve order and start making it")
    public ResponseEntity<OrderReceivedDto> recieveOrder(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Used to fulfill order, quantity > 0 && FoodItem ID needs to exist") @RequestBody() OrderDto order) {

        LOGGER.info(String.format("Recieved order: %s", order));
        for (OrderItemDto orderItemDto : order.getOrder()) {
            if (orderItemDto.getQuantity() <= 0) {
                throw new MalformedOrderException(String.format("Quantity <= 0 %s", orderItemDto));
            }
        }

        CustomerOrder customerOrder = CustomerOrder.builder()
                .dateTime(LocalDateTime.now())
                .status(WorkStatus.PREPARING).build();
        customerOrderRepository.save(customerOrder);

        List<OrderItem> orderItems = new ArrayList<>();
        for (OrderItemDto orderItemDto : order.getOrder()) {

            FoodItem foodItem = foodItemRepository.findById(orderItemDto.getFoodId())
                    .orElseThrow(() -> new FoodItemNotFoundException(orderItemDto.getFoodId()));

            orderItems.add(OrderItem.builder()
                    .customerOrder(customerOrder)
                    .foodItem(foodItem)
                    .id(new OrderItemKey(customerOrder.getId(), foodItem.getId()))
                    .quantity(orderItemDto.getQuantity())
                    .quantityMade(0)
                    .cost(foodItem.getCost().multiply(BigDecimal.valueOf(orderItemDto.getQuantity())))
                    .status(WorkStatus.PREPARING)
                    .build());
        }

        orderItemRepository.saveAll(orderItems);
        kitchen.prepareOrder(customerOrder);
        return ResponseEntity.ok(new OrderReceivedDto(customerOrder.getId()));
    }

    @GetMapping("/orderStatus")
    @Operation(summary = "Check on the status of an order")
    public ResponseEntity<OrderStatusDto> orderStatus(
            @Parameter(description = "Customer Order Id") @RequestParam("id") int id) {

        CustomerOrder customerOrder = customerOrderRepository.findById(id)
                .orElseThrow(() -> new OrderIdNotFoundException(id));
        OrderStatusDto.OrderStatusDtoBuilder orderStatusDtoBuilder = OrderStatusDto.builder().orderId(id)
                .status(customerOrder.getStatus().toString());

        List<FoodItemStatusDto> foodItemStatusDtos = new ArrayList<>();
        for (OrderItem orderItem : orderItemRepository.findByIdCustomerOrderId(id)) {
            foodItemStatusDtos.add(FoodItemStatusDto.builder()
                    .foodName(orderItem.getFoodItem().getName())
                    .quantity(orderItem.getQuantity())
                    .status(orderItem.getStatus().toString()).build());
        }

        orderStatusDtoBuilder.foodStatus(foodItemStatusDtos);
        return ResponseEntity.ok(orderStatusDtoBuilder.build());
    }

    @GetMapping("/getMenu")
    @Operation(summary = "Get all food items")
    public ResponseEntity<List<FoodItem>> getFoodItems() {
        return ResponseEntity.ok(foodItemRepository.findAll());
    }

}
