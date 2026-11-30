package enset.ma.orderservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Setter @Getter @AllArgsConstructor @NoArgsConstructor @Builder
public class OrderLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;

    private BigDecimal unitPrice;

    private BigDecimal discount;

    private Long productId;

    @ManyToOne
    private Order order;
}
