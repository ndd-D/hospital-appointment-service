package com.ndd.hospitalclient.utils;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class R {
    private int code;
    private String message;
    private Map<String, Object> data = new HashMap<>();

    // 私有构造方法
    private R(int code, String message) {
        this.code = code;
        this.message = message;
    }

    // ---------------------- 链式方法 ----------------------
    // 通用数据添加方法（支持多次调用）
    public R data(String key, Object value) {
        this.data.put(key, value);
        return this;
    }

    // 单数据快速设置（兼容历史写法）
    public R data(Object value) {
        return this.data("data", value); // 使用默认键名
    }

    public R message(String message) {
        this.message = message;
        return this;
    }

    // ---------------------- 静态工厂 ----------------------
    public static R ok() {
        return new R(200, "成功");
    }

    public static R error() {
        return new R(500, "失败");
    }
}