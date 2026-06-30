package com.example.tsubuyaki.repository;

import com.example.tsubuyaki.domain.Post;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.Instant;
import java.util.List;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("h2")
class PostRepositoryTest {

    @Autowired
    private PostRepository postRepository;

    @Test
    @DisplayName("投稿一覧_最新50件取得_作成日時の降順で50件だけ返す")
    void 投稿一覧_最新50件取得_作成日時の降順で50件だけ返す() {
        Instant baseTime = Instant.parse("2026-06-26T09:00:00Z");
        List<Post> posts = IntStream.rangeClosed(0, 50)
                .mapToObj(i -> new Post("user-" + i, "post-" + i, baseTime.plusSeconds(60L * i)))
                .toList();
        postRepository.saveAll(posts);

        List<Post> latestPosts = postRepository.findTop50ByOrderByCreatedAtDesc();

        assertThat(latestPosts).hasSize(50);
        assertThat(latestPosts).extracting(Post::getBody)
                .startsWith("post-50", "post-49", "post-48")
                .endsWith("post-1");
        assertThat(latestPosts).extracting(Post::getBody).doesNotContain("post-0");
    }
}
