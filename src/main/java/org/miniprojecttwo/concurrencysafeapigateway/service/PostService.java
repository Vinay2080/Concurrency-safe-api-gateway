package org.miniprojecttwo.concurrencysafeapigateway.service;

import org.miniprojecttwo.concurrencysafeapigateway.dto.*;

public interface PostService {
    PostResponse createPost(CreatePostRequest createPostRequest);
    CommentResponse addComment(Long postId, CreateCommentRequest createCommentRequest);
    void likePost(Long postId, LikePostRequest likePostRequest);
}
