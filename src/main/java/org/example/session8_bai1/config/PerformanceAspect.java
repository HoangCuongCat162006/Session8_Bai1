package org.example.session8_bai1.config;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    // Đo thời gian thực thi kiểm kê
    @Around("""
            execution(* com.example.library.service.ProductService.inspectInventory(..))
            """)
    public Object measureTime(ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        System.out.println(
                "Thời gian thực thi: "
                        + (end - start)
                        + " ms"
        );

        return result;
    }
}
