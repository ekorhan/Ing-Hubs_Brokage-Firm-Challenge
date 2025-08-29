package com.nahrok.inghubs_brokagefirmchallenge.config;

import com.nahrok.inghubs_brokagefirmchallenge.dto.Role;
import com.nahrok.inghubs_brokagefirmchallenge.entiy.AssetEntity;
import com.nahrok.inghubs_brokagefirmchallenge.entiy.CustomerEntity;
import com.nahrok.inghubs_brokagefirmchallenge.repository.AssetRepository;
import com.nahrok.inghubs_brokagefirmchallenge.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
@AllArgsConstructor
public class DataInitializer implements ApplicationRunner {

    private final AssetRepository assetRepository;

    private final CustomerRepository customerRepository;


    @Override
    public void run(ApplicationArguments args) {
        List<AssetEntity> assets = new ArrayList<>();
        assets.add(new AssetEntity(1L, "TRY", BigDecimal.valueOf(1000), BigDecimal.valueOf(1000)));
        assets.add(new AssetEntity(1L, "EUR", BigDecimal.valueOf(1000), BigDecimal.valueOf(1000)));
        assets.add(new AssetEntity(1L, "USD", BigDecimal.valueOf(1000), BigDecimal.valueOf(1000)));

        assets.add(new AssetEntity(2L, "TRY", BigDecimal.valueOf(1000), BigDecimal.valueOf(1000)));
        assets.add(new AssetEntity(2L, "ING", BigDecimal.valueOf(1000), BigDecimal.valueOf(1000)));
        assetRepository.saveAll(assets);

        CustomerEntity customer = new CustomerEntity();
        customer.setUsername("user");
        customer.setPassword("$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi");//password
        customerRepository.save(customer);

        CustomerEntity admin = new CustomerEntity();
        admin.setUsername("admin");
        admin.setPassword("$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi");
        admin.setRole(Role.ADMIN);
        customerRepository.save(admin);
    }
}
