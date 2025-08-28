package com.nahrok.inghubs_brokagefirmchallenge.entiy;

import com.nahrok.inghubs_brokagefirmchallenge.dto.Side;
import com.nahrok.inghubs_brokagefirmchallenge.dto.Status;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "orders")
@Data
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private Long customerId;
    private String assetName;
    @Enumerated(EnumType.STRING)
    private Side orderSide;
    private Integer size;
    private Integer usableSize;
    private Double price;
    @Enumerated(EnumType.STRING)
    private Status status;
    private Date createDate;
}
