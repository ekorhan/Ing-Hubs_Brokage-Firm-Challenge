package com.nahrok.inghubs_brokagefirmchallenge.service;

import com.nahrok.inghubs_brokagefirmchallenge.dto.Side;
import com.nahrok.inghubs_brokagefirmchallenge.dto.exception.InsufficientAssetException;
import com.nahrok.inghubs_brokagefirmchallenge.dto.http.CreateOrderRequest;
import com.nahrok.inghubs_brokagefirmchallenge.entiy.AssetEntity;
import com.nahrok.inghubs_brokagefirmchallenge.repository.AssetRepository;
import com.nahrok.inghubs_brokagefirmchallenge.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {
    @Mock
    private OrderRepository orderRepository;

    @Mock
    private AssetRepository assetRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void createBuyOrder_SufficientFunds_Success() {
        CreateOrderRequest request = new CreateOrderRequest(1L, "EUR", Side.BUY,
                BigDecimal.valueOf(20), BigDecimal.valueOf(50));

        AssetEntity tryAsset = new AssetEntity(1L, "TRY", BigDecimal.valueOf(1000), BigDecimal.valueOf(1000));

        when(assetRepository.findByCustomerIdAndAssetName(1L, "TRY"))
                .thenReturn(Optional.of(tryAsset));

        assertDoesNotThrow(() -> orderService.createOrder(request));
    }

    @Test
    void createBuyOrder_InsufficientFunds_ThrowsException() {
        CreateOrderRequest request = new CreateOrderRequest(1L, "EUR", Side.BUY,
                BigDecimal.valueOf(10), BigDecimal.valueOf(150));

        AssetEntity mainCurrency = new AssetEntity(1L, "TRY", BigDecimal.valueOf(1000), BigDecimal.valueOf(1000));

        when(assetRepository.findByCustomerIdAndAssetName(1L, mainCurrency.getAssetName()))
                .thenReturn(Optional.of(mainCurrency));

        assertThrows(InsufficientAssetException.class, () -> orderService.createOrder(request));
    }
}