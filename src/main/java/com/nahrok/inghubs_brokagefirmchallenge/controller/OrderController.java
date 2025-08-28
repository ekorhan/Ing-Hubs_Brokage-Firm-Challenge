package com.nahrok.inghubs_brokagefirmchallenge.controller;

import com.nahrok.inghubs_brokagefirmchallenge.dto.http.CreateOrderRequest;
import com.nahrok.inghubs_brokagefirmchallenge.dto.http.DeleteOrderRequest;
import com.nahrok.inghubs_brokagefirmchallenge.dto.http.ListOrderRequest;
import com.nahrok.inghubs_brokagefirmchallenge.entiy.OrderEntity;
import com.nahrok.inghubs_brokagefirmchallenge.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/createOrder")
    public void createOrder(@RequestBody CreateOrderRequest request) {
        orderService.createOrder(request);
    }

    @GetMapping("/listOrder")
    public List<OrderEntity> listOrder(@RequestBody ListOrderRequest request) {
        return orderService.listOrder(request);
    }

    @DeleteMapping("/deleteOrder")
    public void deleteOrder(@RequestBody DeleteOrderRequest request) {
        orderService.deleteOrder(request);
    }
}
