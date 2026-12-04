package ma.fieldops.backend.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "customers")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 200)
    private String name;
    @Column(nullable = false, length = 50)
    private String type;
    @Column(nullable = false, length = 255)
    private String address;
    @Column(nullable = false, length = 30)
    private String phone;
    @Column(nullable = false, length = 100)
    private String city;
    @Column(nullable = false, length = 150)
    private String contactName;
    private Double latitude;
    private Double longitude;
}