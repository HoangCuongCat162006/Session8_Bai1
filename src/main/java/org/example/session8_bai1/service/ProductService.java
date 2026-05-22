package org.example.session8_bai1.service;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.session8_bai1.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // Hàm nhập kho
    @Transactional
    public void stockIn(String sku,
                        Integer quantity,
                        String username,
                        String role) {

        int result = productRepository.stockIn(sku, quantity);

        if (result == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm");
        }
    }

    // Hàm xuất kho
    @Transactional
    public void stockOut(String sku,
                         Integer quantity,
                         String username,
                         String role) {

        int result = productRepository.stockOut(sku, quantity);

        if (result == 0) {
            throw new RuntimeException("Không đủ hàng hoặc không tìm thấy sản phẩm");
        }
    }

    // Hàm kiểm kê kho
    public String inspectInventory() {

        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "Đã kiểm kê kho";
    }

    // Hàm xóa sản phẩm
    public void deleteProduct(Long id,
                              String username,
                              String role) {

        productRepository.deleteById(id);
    }
}
