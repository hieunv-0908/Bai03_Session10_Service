package re.bai03_session10_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.bai03_session10_service.dto.InventoryRequestDTO;
import re.bai03_session10_service.dto.KeeperRequestDTO;
import re.bai03_session10_service.entity.Product;
import re.bai03_session10_service.entity.WarehouseKeeper;
import re.bai03_session10_service.repository.WarehouseKeeperRepository;
import re.bai03_session10_service.service.InventoryService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class WarehouseController {

    private final InventoryService inventoryService;
    private final WarehouseKeeperRepository warehouseKeeperRepository;

    @PostMapping("/keepers")
    public ResponseEntity<?> createKeeper(@RequestBody KeeperRequestDTO request) {
        try {
            WarehouseKeeper keeper = new WarehouseKeeper();
            keeper.setFullName(request.getFullName());
            keeper.setStaffCode(request.getStaffCode());

            WarehouseKeeper savedKeeper = warehouseKeeperRepository.save(keeper);
            log.info("Tạo nhân viên kho mới: StaffCode={}, Name={}", savedKeeper.getStaffCode(), savedKeeper.getFullName());
            return ResponseEntity.ok(savedKeeper);
        } catch (Exception e) {
            log.error("Lỗi khi tạo nhân viên kho: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Lỗi: " + e.getMessage());
        }
    }

    @PostMapping("/inventory/import")
    public ResponseEntity<?> importInventory(@RequestBody InventoryRequestDTO request) {
        try {
            inventoryService.importInventory(request);
            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Nhập kho thành công");
            response.put("sku", request.getSku());
            response.put("quantity", request.getQuantity());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            log.warn("Lỗi nghiệp vụ nhập kho: {}", e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        } catch (Exception e) {
            log.error("Lỗi hệ thống khi nhập kho: {}", e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", "Lỗi hệ thống: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @PostMapping("/inventory/export")
    public ResponseEntity<?> exportInventory(@RequestBody InventoryRequestDTO request) {
        try {
            inventoryService.exportInventory(request);
            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Xuất kho thành công");
            response.put("sku", request.getSku());
            response.put("quantity", request.getQuantity());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            log.warn("Lỗi nghiệp vụ xuất kho: {}", e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        } catch (Exception e) {
            log.error("Lỗi hệ thống khi xuất kho: {}", e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", "Lỗi hệ thống: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping("/inventory/low-stock")
    public ResponseEntity<?> getLowStock() {
        try {
            List<Product> lowStockProducts = inventoryService.getLowStockProducts();
            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("count", lowStockProducts.size());
            response.put("products", lowStockProducts);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Lỗi khi kiểm kê kho: {}", e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", "Lỗi: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}

