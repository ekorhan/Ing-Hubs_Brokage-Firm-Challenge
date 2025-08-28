package com.nahrok.inghubs_brokagefirmchallenge.repository;

import com.nahrok.inghubs_brokagefirmchallenge.entiy.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    List<OrderEntity> findByCustomerIdAndCreateDateIsBetween(Long customerId, Date startDate, Date endDate);
}
