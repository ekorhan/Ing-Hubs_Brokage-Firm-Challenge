package com.nahrok.inghubs_brokagefirmchallenge.dto.http;

import com.nahrok.inghubs_brokagefirmchallenge.dto.Side;
import com.nahrok.inghubs_brokagefirmchallenge.dto.Status;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class ListOrderResponse {
    private String assetName;
    private Side orderSide;
    private Integer size;
    private Integer usableSize;
    private Double price;
    private Status status;
    private Date date;
}
