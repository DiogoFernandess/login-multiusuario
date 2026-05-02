package velaire.login.business.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddressDto {
    private UUID id;
    private String street;
    private Long number;
    private String description;
    private String city;
    private String state;
    private String cep;
}
