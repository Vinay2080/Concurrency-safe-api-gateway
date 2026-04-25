package org.miniprojecttwo.concurrencysafeapigateway.dto;

import jakarta.validation.constraints.NotNull;

public record LikePostRequest(
        @NotNull Long userId
) {
}
