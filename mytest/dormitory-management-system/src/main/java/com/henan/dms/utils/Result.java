package com.henan.dms.utils;

import lombok.Data;

/**
 * 统一响应结果类
 */
@Data
public class Result {
    private Integer code;
    private Boolean status;
    private String message;
    private Object data;

    private Result() {}

    private Result(Integer code, Boolean status, String msg, Object data) {
        this.code = code;
        this.status = status;
        this.message = msg;
        this.data = data;
    }

    public static Result success(Object data) {
        return new Result(20000, true, "操作成功", data);
    }

    public static Result success(String msg, Object data) {
        return new Result(20000, true, msg, data);
    }

    public static Result fail(Integer code, String msg) {
        return new Result(code, false, msg, null);
    }

    public static Result fail(String msg) {
        return new Result(500, false, msg, null);
    }

    public static Result error(String msg) {
        return new Result(500, false, msg, null);
    }
}
