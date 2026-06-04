package re.bai03_session10_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KeeperRequestDTO {
    private String fullName;
    private String staffCode;
}

