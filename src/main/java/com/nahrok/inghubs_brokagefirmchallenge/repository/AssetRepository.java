package com.nahrok.inghubs_brokagefirmchallenge.repository;

import com.nahrok.inghubs_brokagefirmchallenge.entiy.AssetEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.List;
import java.util.Optional;

public interface AssetRepository extends JpaRepository<AssetEntity, Long> {
    List<AssetEntity> findByCustomerId(Long customerId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<AssetEntity> findByCustomerIdAndAssetName(Long customerId, String assetName);
}
