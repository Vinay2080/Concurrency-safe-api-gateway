package org.miniprojecttwo.concurrencysafeapigateway.repository;

import org.miniprojecttwo.concurrencysafeapigateway.model.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostLikeRepository extends JpaRepository<PostLike, Long> {

    boolean existsByPostIdAndUserId(Long postId, Long userId);
}