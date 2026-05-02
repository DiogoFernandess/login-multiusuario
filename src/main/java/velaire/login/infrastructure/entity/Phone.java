package velaire.login.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table (name = "phone")
@Builder
public class Phone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;
    @Column(name = "number" , length = 10)
    private String number;
    @Column(name = "ddd" , length = 3)
    private String ddd;
    @Column(name = "user_id")
    private UUID user_id;
}
