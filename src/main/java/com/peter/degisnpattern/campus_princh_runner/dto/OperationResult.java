package com.peter.degisnpattern.campus_princh_runner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OperationResult <T> {
    private int code;
    private boolean success;
    private String message;
    private T data;
}
