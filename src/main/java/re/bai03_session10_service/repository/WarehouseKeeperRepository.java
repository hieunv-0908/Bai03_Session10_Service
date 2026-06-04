package re.bai03_session10_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import re.bai03_session10_service.entity.WarehouseKeeper;

import java.util.Optional;

@Repository
public interface WarehouseKeeperRepository extends JpaRepository<WarehouseKeeper, Long> {
    Optional<WarehouseKeeper> findByStaffCode(String staffCode);
}

