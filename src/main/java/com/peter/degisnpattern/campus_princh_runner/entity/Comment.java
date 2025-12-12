package com.peter.degisnpattern.campus_princh_runner.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Comment {
    private Long id;
    private Long taskId;
    private Long userId;
    private String userNickname;
    private String userAvatar;
    private Integer rating;
    private String content;
    private LocalDateTime createdAt;
}
