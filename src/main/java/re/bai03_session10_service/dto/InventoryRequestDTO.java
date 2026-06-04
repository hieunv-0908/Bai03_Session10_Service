package re.bai03_session10_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryRequestDTO {
    private String sku;
    private Long quantity;
    private Long keeperId;
}

