package velaire.login.business.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;
import velaire.login.business.UserService;
import velaire.login.business.dto.AddressDto;
import velaire.login.business.dto.PhoneDto;
import velaire.login.business.dto.UserDto;
import velaire.login.infrastructure.security.JwtUtil;
import velaire.login.infrastructure.security.SecurityConfig;

import java.util.UUID;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Tag(name = "User", description = "User Register and Login")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class UserController {

        private final UserService userService;
        private final AuthenticationManager authenticationManager;
        private final JwtUtil jwtUtil;


        @PostMapping
        @Operation(summary = "Salvar Usuários", description = "Cria um novo usuário")
        @ApiResponse(responseCode = "200", description = "Usuário salvo com sucesso")
        @ApiResponse(responseCode = "409", description = "Usuário já cadastrado")
        @ApiResponse(responseCode = "500", description = "Erro no servidor")
        @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
        public ResponseEntity<UserDto> saveUser(@RequestBody UserDto userDto){
            return ResponseEntity.ok(userService.saveUser(userDto));
        }

        @PostMapping("/login")
        @Operation(summary = "User Login", description = "User Login")
        @ApiResponse(responseCode = "200", description = "Usuário logado com sucesso")
        @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
        @ApiResponse(responseCode = "500", description = "Erro no servidor")
        public String login (@RequestBody UserDto userDto){
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(userDto.getEmail(),
                            userDto.getPassword()
                    )
            );
                String role = authentication.getAuthorities().stream()
                        .findFirst() // Pega a primeira role que encontrar
                        .map(GrantedAuthority::getAuthority) // Converte para String
                        .orElse("ROLE_USER");

            return "Bearer " + jwtUtil.generateToken(authentication.getName(), role);
        }

        @GetMapping
        @Operation(summary = "Buscar dados de usuários por email", description = "Buscar dados do usuário")
        @ApiResponse(responseCode = "200", description = "Usuário encontrado")
        @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
        @ApiResponse(responseCode = "500", description = "Erro no servidor")
        @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
        public ResponseEntity<UserDto> findUserByEmail(@RequestParam("email") String email) {
            return ResponseEntity.ok(userService.findUserByEmail(email));
        }

        @DeleteMapping("/{email}")
        @Operation(summary = "Deletar usuários por Id", description = "Deleta usuário")
        @ApiResponse(responseCode = "200", description = "Usuário deletado com sucesso")
        @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
        @ApiResponse(responseCode = "500", description = "Erro no servidor")
        @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
        public ResponseEntity<Void> deleteUserByEmail(@PathVariable String email){
            userService.deleteUserByEmail(email);
            return ResponseEntity.ok().build();
        }

        @PutMapping
        @Operation(summary = "Atualizar dados de Usuários", description = "Atualiza dados do usuário")
        @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso")
        @ApiResponse(responseCode = "403", description = "Usuário não cadastrado")
        @ApiResponse(responseCode = "500", description = "Erro no servidor")
        @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
        public ResponseEntity<UserDto> updateUserData(@RequestBody UserDto dto,
                                                               @RequestHeader("Authorization") String token){
            return ResponseEntity.ok(userService.updateUserData(token,dto));
        }

        @PutMapping("/endereco")
        @Operation(summary = "Atualiza endereço do usuário", description = "Atualiza endereço do usuário")
        @ApiResponse(responseCode = "200", description = "Endereço atualizado com sucesso")
        @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
        @ApiResponse(responseCode = "500", description = "Erro no servidor")
        @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
        public ResponseEntity<AddressDto> updateAddress(@RequestBody AddressDto dto, @PathVariable UUID id){

            return ResponseEntity.ok(userService.updateAddress(id, dto));
        }

        @PutMapping("/telefone")
        @Operation(summary = "Atualiza telefone do usuário", description = "Atualiza telefone do usuário")
        @ApiResponse(responseCode = "200", description = "Telefone atualizado com sucesso")
        @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
        @ApiResponse(responseCode = "500", description = "Erro no servidor")
        @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
        public ResponseEntity<PhoneDto> updatePhone(@RequestBody PhoneDto dto, @PathVariable UUID id){

            return ResponseEntity.ok(userService.updatePhone(id, dto));
        }

        @PostMapping("/endereco")
        @Operation(summary = "Salva endereço do usuário", description = "Salva endereço do usuário")
        @ApiResponse(responseCode = "200", description = "Endereço salvo com sucesso")
        @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
        @ApiResponse(responseCode = "500", description = "Erro no servidor")
        @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
        public ResponseEntity<AddressDto> registerAddress(@RequestBody AddressDto dto,
                                                            @RequestHeader("Authorization") String token){
            return ResponseEntity.ok(userService.registerAddress(token, dto));
        }

        @PostMapping("/telefone")
        @Operation(summary = "Salva telefone do usuário", description = "Salva telefone do usuário")
        @ApiResponse(responseCode = "200", description = "Telefone salvo com sucesso")
        @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
        @ApiResponse(responseCode = "500", description = "Erro no servidor")
        @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
        public ResponseEntity<PhoneDto> registerAddress(@RequestBody PhoneDto dto,
                                                            @RequestHeader("Authorization") String token){

            return ResponseEntity.ok(userService.registerPhone(token, dto));
        }


    }
