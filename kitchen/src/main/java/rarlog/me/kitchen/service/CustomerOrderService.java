package rarlog.me.kitchen.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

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

@Service
@RequiredArgsConstructor
public class CustomerOrderService {

    private final CustomerOrderRepository customerOrderRepository;
    private final OrderItemRepository orderItemRepository;
    private final FoodItemRepository foodItemRepository;

    private final Kitchen kitchen;

    private static final Logger LOGGER = LoggerFactory.getLogger(CustomerOrderService.class);

    public OrderReceivedDto orderRecieved(OrderDto order) {
        LOGGER.info(String.format("Recieved order: %s", order));

        var foodMap = new HashMap<Integer, FoodItem>();
        // validate
        for (OrderItemDto orderItemDto : order.getOrder()) {
            if (orderItemDto.getQuantity() <= 0) {
                throw new MalformedOrderException(String.format("Quantity <= 0 %s", orderItemDto));
            }
            foodMap.put(orderItemDto.getFoodId(), foodItemRepository.findById(orderItemDto.getFoodId())
                    .orElseThrow(() -> new FoodItemNotFoundException(orderItemDto.getFoodId())));
        }

        // aggregate & save order
        CustomerOrder customerOrder = CustomerOrder.builder()
                .dateTime(LocalDateTime.now())
                .status(WorkStatus.PREPARING).build();
        customerOrderRepository.save(customerOrder);

        var orderItems = new ArrayList<OrderItem>();
        for (OrderItemDto orderItemDto : order.getOrder()) {
            orderItems.add(OrderItem.builder()
                    .customerOrder(customerOrder)
                    .foodItem(foodMap.get(orderItemDto.getFoodId()))
                    .id(new OrderItemKey(customerOrder.getId(), orderItemDto.getFoodId()))
                    .quantity(orderItemDto.getQuantity())
                    .quantityMade(0)
                    .cost(foodMap.get(orderItemDto.getFoodId()).getCost()
                            .multiply(BigDecimal.valueOf(orderItemDto.getQuantity())))
                    .status(WorkStatus.PREPARING)
                    .build());
        }

        orderItemRepository.saveAll(orderItems);
        kitchen.prepareOrder(customerOrder);
        return new OrderReceivedDto(customerOrder.getId());
    }

    public OrderStatusDto getOrderStatus(int id) {
        CustomerOrder customerOrder = customerOrderRepository.findById(id)
                .orElseThrow(() -> new OrderIdNotFoundException(id));

        var foodItemStatusDtos = new ArrayList<FoodItemStatusDto>();
        for (OrderItem orderItem : orderItemRepository.findByIdCustomerOrderId(id)) {
            foodItemStatusDtos.add(FoodItemStatusDto.builder()
                    .foodName(orderItem.getFoodItem().getName())
                    .quantity(orderItem.getQuantity())
                    .status(orderItem.getStatus().toString()).build());
        }

        return OrderStatusDto.builder()
                .orderId(id)
                .status(customerOrder.getStatus().toString())
                .foodStatus(foodItemStatusDtos).build();
    }

    public List<FoodItem> getFoodItems() {
        return foodItemRepository.findAll();
    }

}
