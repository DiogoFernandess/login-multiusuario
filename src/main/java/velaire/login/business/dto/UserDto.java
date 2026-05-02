package velaire.login.business.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {
    private String name;
    private Role role;
    private String email;
    private String password;
    private List<AddressDto> address;
    private List<PhoneDto> phones;
}
