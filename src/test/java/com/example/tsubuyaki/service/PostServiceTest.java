package com.example.tsubuyaki.service;

import com.example.tsubuyaki.domain.Post;
import com.example.tsubuyaki.repository.PostRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    @InjectMocks
    private PostService postService;

    @Test
    @DisplayName("投稿一覧_最新投稿取得_Repositoryから最新50件を新着順で取得する")
    void 投稿一覧_最新投稿取得_Repositoryから最新50件を新着順で取得する() {
        Post newest = new Post("suzuki", "最新の投稿です", Instant.parse("2026-06-26T10:00:00Z"));
        Post older = new Post("tanaka", "ひとつ前の投稿です", Instant.parse("2026-06-26T09:00:00Z"));
        given(postRepository.findTop50ByOrderByCreatedAtDesc()).willReturn(List.of(newest, older));

        List<Post> posts = postService.latestPosts();

        assertThat(posts).containsExactly(newest, older);
        verify(postRepository).findTop50ByOrderByCreatedAtDesc();
    }
}
