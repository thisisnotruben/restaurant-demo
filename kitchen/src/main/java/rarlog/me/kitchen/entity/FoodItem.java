package rarlog.me.kitchen.entity;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

import com.opencsv.bean.CsvBindByName;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@Table(name = "food_item")
public class FoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @OneToMany(mappedBy = "foodItem")
    private List<OrderItem> orderItems;

    @CsvBindByName
    @Column(nullable = false, length = 500)
    private String name;

    @CsvBindByName
    @Column(nullable = false, length = 1000)
    private String description;

    @CsvBindByName
    @Column(nullable = false, length = 500)
    private String category;

    @CsvBindByName
    private BigDecimal cost;

    @CsvBindByName(column = "preperation_time_sec_min")
    @Column(name = "preperation_time_sec_min")
    private int preperationTimeSecMin;

    @CsvBindByName(column = "preperation_time_sec_max")
    @Column(name = "preperation_time_sec_max")
    private int preperationTimeSecMax;

    public int getPreperationTime() {
        Random random = new Random();
        return random.nextInt(getPreperationTimeSecMax() - getPreperationTimeSecMin())
                + getPreperationTimeSecMin();
    }
}
