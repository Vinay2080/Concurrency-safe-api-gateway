package org.miniprojecttwo.concurrencysafeapigateway.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import static jakarta.persistence.GenerationType.SEQUENCE;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "users", indexes = @Index(name = "idx_users_username", columnList = "username", unique = true))

public class User {
    @Id
    @GeneratedValue(strategy = SEQUENCE)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    private String username;

    @Column(name = "is_premium", nullable = false)
    private boolean isPremium = false;

}
