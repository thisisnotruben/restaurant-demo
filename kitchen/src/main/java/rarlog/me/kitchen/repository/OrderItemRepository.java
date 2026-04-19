package rarlog.me.kitchen.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rarlog.me.kitchen.entity.OrderItem;
import rarlog.me.kitchen.entity.OrderItemKey;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemKey> {

    List<OrderItem> findByIdCustomerOrderId(int orderId);

}
