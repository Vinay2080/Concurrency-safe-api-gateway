package org.miniprojecttwo.concurrencysafeapigateway.dto;

import jakarta.validation.constraints.*;
import org.miniprojecttwo.concurrencysafeapigateway.enums.AuthorType;

public record CreateCommentRequest(
        @NotNull AuthorType authorType,
        @NotNull Long authorId,
        @NotBlank @Size(max = 3000) String content,
        @Min(1) @Max(20) int depthLevel
) {
}
