package org.miniprojecttwo.concurrencysafeapigateway.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.miniprojecttwo.concurrencysafeapigateway.dto.*;
import org.miniprojecttwo.concurrencysafeapigateway.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    public ResponseEntity<PostResponse> createPost(
            @RequestBody
            @Valid CreatePostRequest request
    ) {
        PostResponse created = postService.createPost(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PostMapping("/{postId}/comments")
    public ResponseEntity<CommentResponse> addComment(
            @PathVariable Long postId,
            @RequestBody @Valid CreateCommentRequest request
    ) {
        CommentResponse created = postService.addComment(postId, request);
        // instead of hardcoding the url, we can use ServletUriComponentsBuilder to build it dynamically based on the request or current HTTP basically.
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PostMapping("/{postId}/like")
    public ResponseEntity<Void> likePost(@PathVariable Long postId,
                                         @RequestBody @Valid LikePostRequest req) {
        postService.likePost(postId, req);
        return ResponseEntity.noContent().build();
    }
}
