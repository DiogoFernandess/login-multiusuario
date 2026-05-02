package velaire.login.business.converter;
import org.springframework.stereotype.Component;
import velaire.login.business.dto.AddressDto;
import velaire.login.business.dto.PhoneDto;
import velaire.login.business.dto.UserDto;
import velaire.login.infrastructure.entity.Address;
import velaire.login.infrastructure.entity.Phone;
import velaire.login.infrastructure.entity.User;

import java.util.List;
import java.util.UUID;

@Component
public class UserConverter {
    public User toUser(UserDto userDto){
        return User.builder()
                .name(userDto.getName())
                .email(userDto.getEmail())
                .password(userDto.getPassword())
                .role(userDto.getRole())
                .address(userDto.getAddress() !=null ?
                        toAddressList(userDto.getAddress()) : null)
                .phones(userDto.getPhones() !=null ?
                        toPhoneList(userDto.getPhones()) : null)
                .build();
    }

    public List<Address> toAddressList(List<AddressDto> addressesDtos){
        return addressesDtos.stream().map(this::toAddress).toList();

    }
    public Address toAddress(AddressDto addressDto){
        return Address.builder()
                .street(addressDto.getStreet())
                .number(addressDto.getNumber())
                .city(addressDto.getCity())
                .description(addressDto.getDescription())
                .state(addressDto.getState())
                .cep(addressDto.getCep())
                .build();
    }

    public List<Phone> toPhoneList(List<PhoneDto> phoneDtos){
        return phoneDtos.stream().map(this::toPhone).toList();
    }
    public Phone toPhone (PhoneDto phoneDto){
        return Phone.builder()
                .id(phoneDto.getId())
                .number(phoneDto.getNumber())
                .ddd(phoneDto.getDdd())
                .build();
    }


    //Parâmetros utilizando entity's
    public UserDto toUserDto(User user){
        return UserDto.builder()
                .name(user.getName())
                .email(user.getEmail())
                .password(user.getPassword())
                .role(user.getRole())
                .address(user.getAddress() != null ?
                        toAddressDtoList(user.getAddress()) : null)
                .phones(user.getPhones() !=null ?
                        toPhoneDtoList(user.getPhones()) : null)
                .build();
    }

    public List<AddressDto> toAddressDtoList(List<Address> addresses){
        return addresses.stream().map(this::toAddresDto).toList();
    }


    public AddressDto toAddresDto(Address address){
        return AddressDto.builder()
                .id(address.getId())
                .street(address.getStreet())
                .number(address.getNumber())
                .city(address.getCity())
                .description(address.getDescription())
                .state(address.getState())
                .cep(address.getCep())
                .build();
    }

    public List<PhoneDto> toPhoneDtoList(List<Phone> phones){
        return phones.stream().map(this::toPhoneDto).toList();
    }

    //Para endereço entity
    public PhoneDto toPhoneDto(Phone phone){
        return PhoneDto.builder()
                .id(phone.getId())
                .number(phone.getNumber())
                .ddd(phone.getDdd())
                .build();
    }

    public User updateUser (UserDto dto, User entity){
        return User.builder()
                .name(dto.getName()!=null ? dto.getName() : entity.getName())
                .id(entity.getId())
                .password(dto.getPassword()!=null ? dto.getPassword() : entity.getPassword())
                .email(dto.getEmail()!=null ? dto.getEmail() : entity.getEmail())
                .address(entity.getAddress())
                .phones(entity.getPhones())
                .build();
    }

    public Address updateAddress (AddressDto dto, Address entity){
        return Address.builder()
                .id(entity.getId())
                .street(dto.getStreet()!= null ? dto.getStreet() : entity.getStreet())
                .number(dto.getNumber()!= null ? dto.getNumber() : entity.getNumber())
                .city(dto.getCity()!= null ? dto.getCity() : entity.getCity())
                .cep(dto.getCep()!= null ? dto.getCep() : entity.getCep())
                .description(dto.getDescription()!= null ? dto.getDescription() : entity.getDescription())
                .state(dto.getState()!= null ? dto.getState() : entity.getState())
                .build();
    }

    public Phone updatePhone (PhoneDto dto, Phone entity){
        return Phone.builder()
                .id(entity.getId())
                .number(dto.getNumber()!= null ? dto.getNumber() : entity.getNumber())
                .ddd(dto.getDdd()!=null ? dto.getDdd() : entity.getDdd())
                .build();
    }

    public Address toAddressEntity(AddressDto dto, UUID user_id){
        return Address.builder()
                .street(dto.getStreet())
                .city(dto.getCity())
                .cep(dto.getCep())
                .description(dto.getDescription())
                .state(dto.getState())
                .number(dto.getNumber())
                .user_id(user_id)
                .build();
    }

    public Phone toPhoneEntity(PhoneDto dto, UUID user_id){
        return Phone.builder()
                .ddd(dto.getDdd())
                .number(dto.getNumber())
                .user_id(user_id)
                .build();
    }
}
