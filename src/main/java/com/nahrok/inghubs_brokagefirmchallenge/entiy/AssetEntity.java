package com.nahrok.inghubs_brokagefirmchallenge.entiy;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "assets")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssetEntity {
    @Id
    @GeneratedValue
    private Long id;
    private Long customerId;
    private String assetName;
    private BigDecimal size = BigDecimal.ZERO;
    private BigDecimal usableSize = BigDecimal.ZERO;

    public AssetEntity(Long customerId, String assetName, BigDecimal size, BigDecimal usableSize) {
        this.customerId = customerId;
        this.assetName = assetName;
        this.size = size;
        this.usableSize = usableSize;
    }

    public AssetEntity(Long customerId, String assetName) {
        this.customerId = customerId;
        this.assetName = assetName;
    }
}
