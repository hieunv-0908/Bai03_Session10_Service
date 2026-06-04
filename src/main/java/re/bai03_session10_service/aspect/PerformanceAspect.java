package re.bai03_session10_service.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Pointcut("execution(* re.bai03_session10_service.service.InventoryService.*(..))")
    public void inventoryServiceMethods() {}

    @Around("inventoryServiceMethods()")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().getName();

        try {
            Object result = joinPoint.proceed();
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;

            log.info("Hàm {} chạy mất {} ms", methodName, executionTime);

            if (executionTime > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)", methodName, executionTime);
            }

            return result;
        } catch (IllegalArgumentException e) {
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            log.warn("Hàm {} thất bại sau {} ms: {}", methodName, executionTime, e.getMessage());
            throw e;
        } catch (Exception e) {
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            log.error("Hàm {} lỗi hệ thống sau {} ms: {}", methodName, executionTime, e.getMessage());
            throw e;
        }
    }
}

