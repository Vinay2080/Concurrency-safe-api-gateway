package org.miniprojecttwo.concurrencysafeapigateway.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

import static jakarta.persistence.GenerationType.SEQUENCE;

@Getter
@Setter
@Entity
@Table(name = "post_like",
        uniqueConstraints = @UniqueConstraint(name = "uk_post_like_post_id_user_id", columnNames = {"post_id", "user_id"}),
        indexes = {
                @Index(name = "idx_post_like_post_id", columnList = "post_id"),
                @Index(name = "idx_post_like_user_id", columnList = "user_id")
        }
)
public class PostLike {

    @Id
    @GeneratedValue(strategy = SEQUENCE)
    private Long id;


    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id", nullable = false, foreignKey = @ForeignKey(name = "fk_post_like_post_id"))
    private Post post;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_post_like_user_id"))
    private User user;

    @Column(updatable = false, nullable = false)
    private Instant createdAt;

    @PrePersist
    void prePersist() {
        this.createdAt = Instant.now();
    }
}