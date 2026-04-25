package org.miniprojecttwo.concurrencysafeapigateway.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.miniprojecttwo.concurrencysafeapigateway.dto.*;
import org.miniprojecttwo.concurrencysafeapigateway.model.Comment;
import org.miniprojecttwo.concurrencysafeapigateway.model.Post;
import org.miniprojecttwo.concurrencysafeapigateway.model.PostLike;
import org.miniprojecttwo.concurrencysafeapigateway.model.User;
import org.miniprojecttwo.concurrencysafeapigateway.repository.CommentRepository;
import org.miniprojecttwo.concurrencysafeapigateway.repository.PostLikeRepository;
import org.miniprojecttwo.concurrencysafeapigateway.repository.PostRepository;
import org.miniprojecttwo.concurrencysafeapigateway.repository.UserRepository;
import org.springframework.modulith.NamedInterface;
import org.springframework.stereotype.Service;

@NamedInterface
@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    private final PostLikeRepository postLikeRepository;
    private final UserRepository userRepository;

    public PostServiceImpl(PostRepository postRepository, CommentRepository commentRepository, PostLikeRepository postLikeRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
        this.postLikeRepository = postLikeRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public PostResponse createPost(CreatePostRequest request) {
        Post post = new Post();
        post.setAuthorType(request.authorType());
        post.setAuthorId(request.authorId());
        post.setContent(request.content());

        Post saved = postRepository.save(post);
        return new PostResponse(saved.getId(), saved.getAuthorType(), saved.getAuthorId(), saved.getContent(), saved.getCreatedAt());

    }

    @Override
    @Transactional
    public CommentResponse addComment(Long postId, CreateCommentRequest createCommentRequest) {
        Post post = postRepository.findById(postId).orElseThrow(() -> new EntityNotFoundException("Post not found with id: " + postId));

        Comment comment = new Comment();
        comment.setAuthorType(createCommentRequest.authorType());
        comment.setAuthorId(createCommentRequest.authorId());
        comment.setContent(createCommentRequest.content());
        comment.setDepthLevel(createCommentRequest.depthLevel());
        comment.setPost(post);

        Comment saved = commentRepository.save(comment);
        return new CommentResponse(saved.getId(), post.getId(), saved.getAuthorType(), saved.getAuthorId(), saved.getContent(), saved.getDepthLevel(), saved.getCreatedAt());
    }

    @Override
    public void likePost(Long postId, LikePostRequest likePostRequest) {
        if (postLikeRepository.existsByPostIdAndUserId(postId, likePostRequest.userId())) {
            throw new IllegalStateException("User has already liked this post");
        }

        Post post = postRepository.findById(postId).orElseThrow(() -> new EntityNotFoundException("Post not found with id: " + postId));

        User user = userRepository.findById(likePostRequest.userId()).orElseThrow(() -> new EntityNotFoundException("User not found with id: " + likePostRequest.userId()));

        PostLike postLike = new PostLike();
        postLike.setPost(post);
        postLike.setUser(user);

        postLikeRepository.save(postLike);
    }
}
