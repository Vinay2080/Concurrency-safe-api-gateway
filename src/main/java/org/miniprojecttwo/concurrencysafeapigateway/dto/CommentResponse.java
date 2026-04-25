package org.miniprojecttwo.concurrencysafeapigateway.dto;

import org.miniprojecttwo.concurrencysafeapigateway.enums.AuthorType;

import java.time.Instant;

public record CommentResponse(
        Long id,
        Long postId,
        AuthorType authorType,
        Long authorId,
        String content,
        int depthLevel,
        Instant createdAt
) {
}
