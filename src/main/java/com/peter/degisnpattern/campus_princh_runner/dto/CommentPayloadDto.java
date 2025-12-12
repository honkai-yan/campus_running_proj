package com.peter.degisnpattern.campus_princh_runner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommentPayloadDto {
    private Long taskId;
    private Integer rating;
    private String content;
    private Long userId;
}
