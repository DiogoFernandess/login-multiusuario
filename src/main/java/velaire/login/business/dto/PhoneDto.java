package velaire.login.business.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PhoneDto {
    private UUID id;
    private String number;
    private String ddd;
}
