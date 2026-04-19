package rarlog.me.kitchen.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemKey implements Serializable {

    @Column(name = "order_id")
    private int customerOrderId;

    @Column(name = "food_id")
    private int foodItemId;

}
