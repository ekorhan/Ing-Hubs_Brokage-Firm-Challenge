package com.nahrok.inghubs_brokagefirmchallenge.service;

import com.nahrok.inghubs_brokagefirmchallenge.dto.CreateOrderLogicModel;
import com.nahrok.inghubs_brokagefirmchallenge.dto.Side;
import com.nahrok.inghubs_brokagefirmchallenge.dto.Status;
import com.nahrok.inghubs_brokagefirmchallenge.dto.exception.InsufficientAssetException;
import com.nahrok.inghubs_brokagefirmchallenge.dto.http.CreateOrderRequest;
import com.nahrok.inghubs_brokagefirmchallenge.dto.http.DeleteOrderRequest;
import com.nahrok.inghubs_brokagefirmchallenge.dto.http.ListOrderRequest;
import com.nahrok.inghubs_brokagefirmchallenge.entiy.AssetEntity;
import com.nahrok.inghubs_brokagefirmchallenge.entiy.OrderEntity;
import com.nahrok.inghubs_brokagefirmchallenge.exception.InvalidDateFormatException;
import com.nahrok.inghubs_brokagefirmchallenge.repository.AssetRepository;
import com.nahrok.inghubs_brokagefirmchallenge.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Date;
import java.util.List;

@Service
public class OrderService {
    public static final String MAIN_CURRENCY = "TRY";
    private final OrderRepository orderRepository;
    private final AssetRepository assetRepository;

    public OrderService(OrderRepository orderRepository, AssetRepository assetRepository) {
        this.orderRepository = orderRepository;
        this.assetRepository = assetRepository;
    }

    public void createOrder(CreateOrderRequest request) {
        CreateOrderLogicModel model = processRequest(request);

        validateBusiness(model);

        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setCustomerId(request.getCustomerId());
        orderEntity.setAssetName(request.getAsset());
        orderEntity.setOrderSide(request.getSide());
        orderEntity.setSize(request.getSize());
        orderEntity.setPrice(request.getPrice());
        orderEntity.setStatus(Status.PENDING);
        orderEntity.setCreateDate(new Date());
        orderRepository.save(orderEntity);

        exchange(model);

    }

    private CreateOrderLogicModel processRequest(CreateOrderRequest request) {
        AssetEntity assetEntity = getAssetFromRequest(request);
        BigDecimal cost = request.getSize();
        String exMsg = "Insufficient " + request.getAsset() + " balance";
        if (Side.BUY.equals(request.getSide())) {
            cost = cost.multiply(request.getPrice());
            exMsg = "Insufficient TRY balance";
        }
        return new CreateOrderLogicModel(assetEntity, cost, exMsg);
    }

    private AssetEntity getAssetFromRequest(CreateOrderRequest request) {
        if (Side.BUY.equals(request.getSide())) {
            return assetRepository.findByCustomerIdAndAssetName(request.getCustomerId(), MAIN_CURRENCY)
                    .orElse(new AssetEntity(request.getCustomerId(), "TRY"));
        } else {
            return assetRepository.findByCustomerIdAndAssetName(request.getCustomerId(), request.getAsset())
                    .orElseThrow(() -> new InsufficientAssetException("Asset not found"));
        }
    }

    private void validateBusiness(CreateOrderLogicModel model) {
        if (model.getAsset().getUsableSize().compareTo(model.getCost()) < 0) {
            throw new InsufficientAssetException(model.getErrorMessage());
        }
    }

    public List<OrderEntity> listOrder(ListOrderRequest request) {
        Date startDate;
        Date endDate;
        try {
            startDate = request.getFotmattedStartDate();
            endDate = request.getFotmattedEndDate();
        } catch (ParseException e) {
            throw new InvalidDateFormatException(request.getStartDate(), request.getEndDate());
        }
        return orderRepository.findByCustomerIdAndCreateDateIsBetween(request.getCustomerId(), startDate, endDate);
    }

    public void deleteOrder(DeleteOrderRequest request) {
        orderRepository.findByIdAndStatus(request.getOrderId(), Status.PENDING).ifPresent(order -> {
            order.setStatus(Status.CANCELED);
            orderRepository.save(order);
        });
    }

    private void exchange(CreateOrderLogicModel model) {
        model.getAsset().setUsableSize(model.getAsset().getUsableSize().subtract(model.getCost()));
        assetRepository.save(model.getAsset());
    }
}
