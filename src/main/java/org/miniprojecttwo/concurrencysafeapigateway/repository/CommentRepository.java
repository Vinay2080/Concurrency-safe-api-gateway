package org.miniprojecttwo.concurrencysafeapigateway.repository;

import org.miniprojecttwo.concurrencysafeapigateway.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}