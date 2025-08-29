package com.nahrok.inghubs_brokagefirmchallenge.dto.http;

import com.nahrok.inghubs_brokagefirmchallenge.dto.Side;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOrderRequest {
    private Long customerId;
    private String asset;
    private Side side;
    private BigDecimal size;
    private BigDecimal price;
}
