package re.bai03_session10_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import re.bai03_session10_service.dto.InventoryRequestDTO;
import re.bai03_session10_service.entity.Product;
import re.bai03_session10_service.entity.WarehouseKeeper;
import re.bai03_session10_service.repository.ProductRepository;
import re.bai03_session10_service.repository.WarehouseKeeperRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository warehouseKeeperRepository;

    @Transactional
    public void importInventory(InventoryRequestDTO request) {
        WarehouseKeeper keeper = warehouseKeeperRepository.findById(request.getKeeperId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã nhân viên kho!"));

        Product product = productRepository.findBySku(request.getSku())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã SKU!"));

        int result = productRepository.increaseQuantityBySku(request.getSku(), request.getQuantity());

        if (result == 0) {
            throw new IllegalArgumentException("Cập nhật số lượng nhập kho thất bại!");
        }

        log.info("Nhập kho thành công: SKU={}, Quantity={}, KeeperId={}, KeeperName={}",
                request.getSku(), request.getQuantity(), keeper.getId(), keeper.getFullName());
    }

    @Transactional
    public void exportInventory(InventoryRequestDTO request) {
        WarehouseKeeper keeper = warehouseKeeperRepository.findById(request.getKeeperId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã nhân viên kho!"));

        Product product = productRepository.findBySku(request.getSku())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã SKU!"));

        if (product.getQuantity() < request.getQuantity()) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }

        int result = productRepository.decreaseQuantityBySku(request.getSku(), request.getQuantity());

        if (result == 0) {
            throw new IllegalArgumentException("Xuất kho thất bại!");
        }

        log.info("Xuất kho thành công: SKU={}, Quantity={}, KeeperId={}, KeeperName={}",
                request.getSku(), request.getQuantity(), keeper.getId(), keeper.getFullName());
    }

    public List<Product> getLowStockProducts() {
        List<Product> lowStockProducts = productRepository.findByQuantityLessThan(5L);
        log.info("Kiểm kê kho: Tìm thấy {} sản phẩm có tồn kho dưới 5", lowStockProducts.size());
        return lowStockProducts;
    }
}

