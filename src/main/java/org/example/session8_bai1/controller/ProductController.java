package org.example.session8_bai1.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.session8_bai1.dto.StockRequest;
import org.example.session8_bai1.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // API nhập kho
    @PostMapping("/stock-in")
    public String stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {

        productService.stockIn(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );

        return "Nhập kho thành công";
    }

    // API xuất kho
    @PostMapping("/stock-out")
    public String stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {

        productService.stockOut(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );

        return "Xuất kho thành công";
    }

    // API kiểm kê
    @GetMapping("/inspect")
    public String inspect() {

        return productService.inspectInventory();
    }

    // API xóa sản phẩm
    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {

        productService.deleteProduct(
                id,
                username,
                role
        );

        return "Xóa thành công";
    }
}
