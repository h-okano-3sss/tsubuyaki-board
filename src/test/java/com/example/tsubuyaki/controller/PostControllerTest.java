package com.example.tsubuyaki.controller;

import com.example.tsubuyaki.domain.Post;
import com.example.tsubuyaki.service.PostService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.List;

import static org.hamcrest.Matchers.contains;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(PostController.class)
class PostControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PostService postService;

    @Test
    @DisplayName("投稿一覧_GET_posts_Serviceの最新投稿をビューに渡して表示する")
    void 投稿一覧_GET_posts_Serviceの最新投稿をビューに渡して表示する() throws Exception {
        Post newest = new Post("suzuki", "最新の投稿です", Instant.parse("2026-06-26T10:00:00Z"));
        Post older = new Post("tanaka", "ひとつ前の投稿です", Instant.parse("2026-06-26T09:00:00Z"));
        given(postService.latestPosts()).willReturn(List.of(newest, older));

        mockMvc.perform(get("/posts"))
                .andExpect(status().isOk())
                .andExpect(view().name("posts/list"))
                .andExpect(model().attribute("posts", contains(newest, older)))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("最新の投稿です")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("ひとつ前の投稿です")));
    }
}
