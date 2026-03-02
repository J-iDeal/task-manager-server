// package com.jili.taskmanager.common;
//
// import lombok.AllArgsConstructor;
// import lombok.Data;
// import lombok.NoArgsConstructor;
//
// @Data
// @NoArgsConstructor
// @AllArgsConstructor
// public class ResponseResult<T> {
//
//     private int code;       // 状态码，例如200表示成功
//     private String message; // 提示信息
//     private T data;         // 返回数据
//
//     // 静态方法快速返回成功
//     public static <T> ResponseResult<T> success(T data) {
//         return new ResponseResult<>(200, "操作成功", data);
//     }
//
//     public static <T> ResponseResult<T> success(T data, String message) {
//         return new ResponseResult<>(200, message, data);
//     }
//
//     // 静态方法快速返回失败
//     public static <T> ResponseResult<T> fail(String message) {
//         return new ResponseResult<>(500, message, null);
//     }
//
//     public static <T> ResponseResult<T> fail(int code, String message) {
//         return new ResponseResult<>(code, message, null);
//     }
// }


package com.jili.taskmanager.common;

import lombok.Data;

@Data
public class ResponseResult<T> {

    private int code;
    private String message;
    private T data;

    public ResponseResult() {
    }

    public ResponseResult(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    // 成功
    public static <T> ResponseResult<T> success(T data) {
        return new ResponseResult<>(200, "操作成功", data);
    }

    public static <T> ResponseResult<T> success(T data, String message) {
        return new ResponseResult<>(200, message, data);
    }

    // 失败
    public static <T> ResponseResult<T> fail(String message) {
        return new ResponseResult<>(500, message, null);
    }

    // 参数错误
    public static <T> ResponseResult<T> badRequest(String message) {
        return new ResponseResult<>(400, message, null);
    }

    // 数据不存在
    public static <T> ResponseResult<T> notFound(String message) {
        return new ResponseResult<>(404, message, null);
    }

    // 数据冲突（比如用户名重复）
    public static <T> ResponseResult<T> conflict(String message) {
        return new ResponseResult<>(409, message, null);
    }
}