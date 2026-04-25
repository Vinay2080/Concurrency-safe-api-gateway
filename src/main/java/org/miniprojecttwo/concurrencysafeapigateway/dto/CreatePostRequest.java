package org.miniprojecttwo.concurrencysafeapigateway.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.miniprojecttwo.concurrencysafeapigateway.enums.AuthorType;

public record CreatePostRequest(
        @NotNull AuthorType authorType,
        @NotNull Long authorId,
        @NotBlank @Size(max = 3000) String content
) {
}
