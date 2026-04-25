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
@Table(name = "bots")
public class Bot {
    @Id
    @GeneratedValue(strategy = SEQUENCE)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "persona_description", nullable = false, length = 1000)
    private String personaDescription;

}
