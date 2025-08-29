package com.nahrok.inghubs_brokagefirmchallenge.service;

import com.nahrok.inghubs_brokagefirmchallenge.dto.Side;
import com.nahrok.inghubs_brokagefirmchallenge.dto.Status;
import com.nahrok.inghubs_brokagefirmchallenge.entiy.AssetEntity;
import com.nahrok.inghubs_brokagefirmchallenge.entiy.OrderEntity;
import com.nahrok.inghubs_brokagefirmchallenge.repository.AssetRepository;
import com.nahrok.inghubs_brokagefirmchallenge.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
public class AdminService {
    public static final String MAIN_CURRENCY = "TRY";

    private final OrderRepository orderRepository;

    private final AssetRepository assetRepository;

    @Transactional
    public void matchOrder(Long orderId) {
        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!Status.PENDING.equals(order.getStatus())) {
            throw new IllegalStateException("Only pending orders can be matched");
        }

        order.setStatus(Status.MATCHED);

        if (order.getOrderSide() == Side.BUY) {
            AssetEntity boughtAsset = assetRepository.findByCustomerIdAndAssetName(
                            order.getCustomerId(), order.getAssetName())
                    .orElse(new AssetEntity(order.getCustomerId(), order.getAssetName()));

            boughtAsset.setSize(boughtAsset.getSize().add(order.getSize()));
            boughtAsset.setUsableSize(boughtAsset.getUsableSize().add(order.getSize()));

            assetRepository.save(boughtAsset);
        } else {
            AssetEntity tryAsset = assetRepository.findByCustomerIdAndAssetName(order.getCustomerId(), MAIN_CURRENCY)
                    .orElse(new AssetEntity(order.getCustomerId(), MAIN_CURRENCY));

            BigDecimal totalRevenue = order.getSize().multiply(order.getPrice());
            tryAsset.setSize(tryAsset.getSize().add(totalRevenue));
            tryAsset.setUsableSize(tryAsset.getUsableSize().add(totalRevenue));

            assetRepository.save(tryAsset);

            AssetEntity soldAsset = assetRepository.findByCustomerIdAndAssetName(
                            order.getCustomerId(), order.getAssetName())
                    .orElseThrow(() -> new RuntimeException("Asset not found"));

            soldAsset.setSize(soldAsset.getSize().subtract(order.getSize()));
        }

        orderRepository.save(order);
    }
}