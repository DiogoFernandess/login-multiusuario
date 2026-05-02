package velaire.login.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table (name = "address")
@Builder
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;
    @Column(name = "street")
    private String street;
    @Column (name = "number" , length = 4)
    private Long number;
    @Column (name = "description" , length = 10)
    private String description;
    @Column (name = "city" , length = 10)
    private String city;
    @Column (name = "state" , length = 2)
    private String state;
    @Column (name = "cep" , length = 9)
    private String cep;
    @Column(name = "user_id")
    private UUID user_id;
}
