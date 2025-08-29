package com.nahrok.inghubs_brokagefirmchallenge.entiy;

import com.nahrok.inghubs_brokagefirmchallenge.dto.Side;
import com.nahrok.inghubs_brokagefirmchallenge.dto.Status;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private Long customerId;
    private String assetName;
    @Enumerated(EnumType.STRING)
    private Side orderSide;
    private BigDecimal size;
    private BigDecimal price;
    @Enumerated(EnumType.STRING)
    private Status status;
    private Date createDate;

    public OrderEntity(Long customerId, String assetName, Side orderSide,
                       BigDecimal size, BigDecimal price) {
        this.customerId = customerId;
        this.assetName = assetName;
        this.orderSide = orderSide;
        this.size = size;
        this.price = price;
    }
}
