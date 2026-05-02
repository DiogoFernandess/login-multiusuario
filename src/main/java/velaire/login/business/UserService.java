package velaire.login.business;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import velaire.login.business.converter.UserConverter;
import velaire.login.business.dto.AddressDto;
import velaire.login.business.dto.PhoneDto;
import velaire.login.business.dto.Role;
import velaire.login.business.dto.UserDto;
import velaire.login.infrastructure.entity.Address;
import velaire.login.infrastructure.entity.Phone;
import velaire.login.infrastructure.entity.User;
import velaire.login.infrastructure.exceptions.ConflictException;
import velaire.login.infrastructure.exceptions.ResourceNotFoundException;
import velaire.login.infrastructure.repository.AddressRepository;
import velaire.login.infrastructure.repository.PhoneRepository;
import velaire.login.infrastructure.repository.UserRepository;
import velaire.login.infrastructure.security.JwtUtil;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final PhoneRepository phoneRepository;
    private final UserConverter userConverter;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserDto saveUser(UserDto dto){
        emailExist(dto.getEmail());
        dto.setPassword(passwordEncoder.encode(dto.getPassword()));
        dto.setRole(Role.USER);
        User user = userConverter.toUser(dto);
        return userConverter.toUserDto(userRepository.save(user));
    }

    public void emailExist(String email){
        try {
            boolean exite = verifyEmailExist(email);
            if (exite) {
                throw new ConflictException("Email já cadastrado" + email);
            }
        } catch (ConflictException e){
            throw new ConflictException("Email já cadastrado" + e.getCause());
        }
    }

    public boolean verifyEmailExist(String email){
        return userRepository.existsByEmail(email);
    }

    public UserDto findUserByEmail(String email) {
        try {
            return userConverter.toUserDto(
                    userRepository.findByEmail(email)
                            .orElseThrow(
                                    () -> new ResourceNotFoundException("Email não encontrado" + email)
                            )
            );
        } catch (ResourceNotFoundException e ){
            throw new ResourceNotFoundException("Email não encontrado" +email);
        }
    }

    public void deleteUserByEmail(String email){ userRepository.deleteByEmail(email);}

    public UserDto updateUserData(String token, UserDto dto){
        //Busca de email do usuário através do token (tira a obrigatoriedade do email)
        String email = jwtUtil.extractUsername(token.substring(7));

        //Criptografia de senha
        dto.setPassword(dto.getPassword()!=null ? passwordEncoder.encode(dto.getPassword()) : null);

        //Busca dos dados do usuário no banco de dados
        User usuarioEntity = userRepository.findByEmail(email).orElseThrow(()->
                new ResourceNotFoundException("Email não localizado"));
        //Mescla dos dados recebidos na requisição DTO com dados do DB
        User usuario = userConverter.updateUser(dto, usuarioEntity);

        //Salva novos dados do usuário convertido e depois converte para usuarioDTO
        return userConverter.toUserDto(userRepository.save(usuario));
    }

    public AddressDto updateAddress(UUID idAddress, AddressDto dto) {

        Address entity = addressRepository.findById(idAddress).orElseThrow(() ->
                new ResourceNotFoundException("Id não encontrado "+ idAddress));

        Address address = userConverter.updateAddress(dto, entity);


        return  userConverter.toAddresDto(addressRepository.save(address));
    }

    public PhoneDto updatePhone(UUID idTelefone, PhoneDto dto){
        Phone entity = phoneRepository.findById(idTelefone).orElseThrow(()->
                new ResourceNotFoundException("Id não encontrado " + idTelefone));

        Phone phone = userConverter.updatePhone(dto, entity);

        return userConverter.toPhoneDto(phoneRepository.save(phone));
    }

    public AddressDto registerAddress(String token, AddressDto dto){
        String email = jwtUtil.extractUsername(token.substring(7));
        User user = userRepository.findByEmail(email).orElseThrow(()->
                new ResourceNotFoundException("Email não localizado" + email));

        Address address = userConverter.toAddressEntity(dto, user.getId());
        return userConverter.toAddresDto(
                addressRepository.save(address));
    }

    public PhoneDto registerPhone(String token, PhoneDto dto){
        String email = jwtUtil.extractUsername(token.substring(7));
        User user = userRepository.findByEmail(email).orElseThrow(()->
                new ResourceNotFoundException("Email não localizado" + email));

        Phone phone = userConverter.toPhoneEntity(dto, user.getId());
        return userConverter.toPhoneDto(
                phoneRepository.save(phone));
    }
}
