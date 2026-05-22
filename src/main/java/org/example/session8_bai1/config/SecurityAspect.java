package org.example.session8_bai1.config;


import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    // Kiểm tra quyền ADMIN trước khi xóa
    @Before("""
            execution(* com.example.library.service.ProductService.deleteProduct(..))
            && args(id, username, role)
            """)
    public void checkDeletePermission(Long id,
                                      String username,
                                      String role) {

        if (!role.equalsIgnoreCase("ADMIN")) {

            throw new SecurityException(
                    "Bạn không có quyền xóa sản phẩm"
            );
        }
    }
}
