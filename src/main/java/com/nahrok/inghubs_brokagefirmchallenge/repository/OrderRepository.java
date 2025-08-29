package com.nahrok.inghubs_brokagefirmchallenge.repository;

import com.nahrok.inghubs_brokagefirmchallenge.dto.Status;
import com.nahrok.inghubs_brokagefirmchallenge.entiy.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    List<OrderEntity> findByCustomerIdAndCreateDateIsBetween(Long customerId, Date startDate, Date endDate);

    Optional<OrderEntity> findByIdAndStatus(Long orderId, Status status);
}
