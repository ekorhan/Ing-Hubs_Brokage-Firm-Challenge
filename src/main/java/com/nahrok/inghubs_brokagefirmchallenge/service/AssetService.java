package com.nahrok.inghubs_brokagefirmchallenge.service;

import com.nahrok.inghubs_brokagefirmchallenge.entiy.AssetEntity;
import com.nahrok.inghubs_brokagefirmchallenge.repository.AssetRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AssetService {
    private AssetRepository assetRepository;

    public List<AssetEntity> listAssets(Long customerId) {
        return assetRepository.findByCustomerId(customerId);
    }
}
