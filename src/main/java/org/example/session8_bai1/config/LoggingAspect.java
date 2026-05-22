package org.example.session8_bai1.config;


import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.example.session8_bai1.entity.InventoryLog;
import org.example.session8_bai1.repository.InventoryLogRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository inventoryLogRepository;

    // Log sau khi nhập kho thành công
    @AfterReturning("""
            execution(* com.example.library.service.ProductService.stockIn(..))
            && args(sku, quantity, username, role)
            """)
    public void logStockIn(String sku,
                           Integer quantity,
                           String username,
                           String role) {

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_IN")
                .detail("Quantity changed: +" + quantity)
                .build();

        inventoryLogRepository.save(log);
    }

    // Log sau khi xuất kho thành công
    @AfterReturning("""
            execution(* com.example.library.service.ProductService.stockOut(..))
            && args(sku, quantity, username, role)
            """)
    public void logStockOut(String sku,
                            Integer quantity,
                            String username,
                            String role) {

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_OUT")
                .detail("Quantity changed: -" + quantity)
                .build();

        inventoryLogRepository.save(log);
    }
}
