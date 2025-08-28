package com.nahrok.inghubs_brokagefirmchallenge.dto.http;

import com.nahrok.inghubs_brokagefirmchallenge.dto.Side;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOrderRequest {
    private Long customerId;
    private String asset;
    private Side side;
    private int size;
    private double price;
}
