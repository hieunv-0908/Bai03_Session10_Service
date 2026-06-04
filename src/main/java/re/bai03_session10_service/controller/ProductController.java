package re.bai03_session10_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.bai03_session10_service.dto.ProductRequestDTO;
import re.bai03_session10_service.entity.Product;
import re.bai03_session10_service.repository.ProductRepository;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductRepository productRepository;

    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody ProductRequestDTO request) {
        try {
            Product product = new Product();
            product.setName(request.getName());
            product.setQuantity(request.getQuantity());
            product.setSku(request.getSku());

            Product savedProduct = productRepository.save(product);
            log.info("Tạo sản phẩm mới: SKU={}, Name={}", savedProduct.getSku(), savedProduct.getName());
            return ResponseEntity.ok(savedProduct);
        } catch (Exception e) {
            log.error("Lỗi khi tạo sản phẩm: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Lỗi: " + e.getMessage());
        }
    }
}

