package org.miniprojecttwo.concurrencysafeapigateway.dto;

import org.miniprojecttwo.concurrencysafeapigateway.enums.AuthorType;

import java.time.Instant;

public record PostResponse(
        Long id,
        AuthorType authorType,
        Long authorId,
        String content,
        Instant createdAt) {
}
