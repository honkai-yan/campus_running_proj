package com.peter.degisnpattern.campus_princh_runner.dto;

import com.peter.degisnpattern.campus_princh_runner.entity.Task;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseGetTaskListDto {
    private Long total;
    private List<Task> items;
}
