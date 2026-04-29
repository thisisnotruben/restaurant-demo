package rarlog.me.kitchen.entity;

import java.math.BigDecimal;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "order_item")
public class OrderItem {

    @EmbeddedId
    private OrderItemKey id;

    @ManyToOne
    @MapsId("customerOrderId")
    @JoinColumn(name = "order_id")
    private CustomerOrder customerOrder;

    @OneToOne
    @MapsId("foodItemId")
    @JoinColumn(name = "food_id")
    private FoodItem foodItem;

    @ColumnDefault("1")
    private int quantity;

    @Column(name = "quantity_made")
    @ColumnDefault("0")
    private int quantityMade;

    private BigDecimal cost;

    @Enumerated(EnumType.STRING)
    private WorkStatus status;

}
