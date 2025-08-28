package com.nahrok.inghubs_brokagefirmchallenge.dto;

import com.nahrok.inghubs_brokagefirmchallenge.entiy.AssetEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateOrderLogicModel {
    private final AssetEntity asset;
    private final double cost;
    private final String errorMessage;
}
