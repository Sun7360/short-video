package com.example.shortmovies.utils;

import lombok.Data;

@Data
public class R {
    static final String SUCCESS = "操作成功！";
    private Object data; //数据属性
    private String msg; //信息属性
    private Integer code; //响应代码

    public R(Object data) {
        this(SUCCESS, data, 200);
    }

    public R(String msg, Integer code) {
        this(msg, null, code);
    }
    public R(String msg, Object data, Integer code) {
        this.data = data;
        this.code = code;
        this.msg = msg;
    }

    /**
     * 返回成功JSON信息
     * @param data
     * @return
     */
    public static R success(Object data) {
        return new R(data);
    }

    /**
     * 返回失败的JSON信息
     * @param msg
     * @return
     */
    public static R failed(String msg) {
        return new R(msg, 500);
    }
}
