package com.nahrok.inghubs_brokagefirmchallenge.service;

import com.nahrok.inghubs_brokagefirmchallenge.dto.Side;
import com.nahrok.inghubs_brokagefirmchallenge.dto.Status;
import com.nahrok.inghubs_brokagefirmchallenge.entiy.AssetEntity;
import com.nahrok.inghubs_brokagefirmchallenge.entiy.OrderEntity;
import com.nahrok.inghubs_brokagefirmchallenge.repository.AssetRepository;
import com.nahrok.inghubs_brokagefirmchallenge.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AdminServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private AssetRepository assetRepository;

    @InjectMocks
    private AdminService adminService;

    @Test
    void matchOrder_PendingBuyOrder_Success() {
        OrderEntity buyOrder = new OrderEntity(1L, "USD", Side.BUY, BigDecimal.valueOf(10), BigDecimal.valueOf(150));
        buyOrder.setId(1L);
        buyOrder.setStatus(Status.PENDING);

        AssetEntity customerAsset = new AssetEntity(1L, "USD", BigDecimal.ZERO, BigDecimal.ZERO);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(buyOrder));
        when(assetRepository.findByCustomerIdAndAssetName(1L, "USD"))
                .thenReturn(Optional.of(customerAsset));
        when(orderRepository.save(any(OrderEntity.class))).thenReturn(buyOrder);
        when(assetRepository.save(any(AssetEntity.class))).thenReturn(customerAsset);

        adminService.matchOrder(1L);

        assertEquals(Status.MATCHED, buyOrder.getStatus());
        assertEquals(new BigDecimal("10"), customerAsset.getSize());
        assertEquals(new BigDecimal("10"), customerAsset.getUsableSize());
        verify(orderRepository).save(buyOrder);
        verify(assetRepository).save(customerAsset);
    }

    @Test
    void matchOrder_NonPendingOrder_ThrowsException() {
        OrderEntity matchedOrder = new OrderEntity(1L, "USD", Side.BUY, BigDecimal.valueOf(10), BigDecimal.valueOf(150));
        matchedOrder.setStatus(Status.MATCHED);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(matchedOrder));

        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> adminService.matchOrder(1L));
        assertEquals("Only pending orders can be matched", exception.getMessage());
    }
}