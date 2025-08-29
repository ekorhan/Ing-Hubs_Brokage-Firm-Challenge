package com.nahrok.inghubs_brokagefirmchallenge.dto;

import com.nahrok.inghubs_brokagefirmchallenge.entiy.AssetEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class CreateOrderLogicModel {
    private final AssetEntity asset;
    private final BigDecimal cost;
    private final String errorMessage;
}
