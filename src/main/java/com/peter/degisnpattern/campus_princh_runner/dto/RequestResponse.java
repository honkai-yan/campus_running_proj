package com.peter.degisnpattern.campus_princh_runner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RequestResponse <T> {
    private int code;
    private String message;
    private T data;

    static public <T> RequestResponse<T> success() {
        return new RequestResponse<>(200, "操作成功", null);
    }

    static public <T> RequestResponse<T> success(String msg, T data) {
        return new RequestResponse<>(200, msg, data);
    }

    static public <T> RequestResponse<T> error() {
        return new RequestResponse<>(400, "操作失败", null);
    }

    static public <T> RequestResponse<T> error(String msg) {
        return new RequestResponse<>(400, msg, null);
    }

    static public <T> RequestResponse<T> error(int code, String msg) {
        return new RequestResponse<>(code, msg, null);
    }
}
