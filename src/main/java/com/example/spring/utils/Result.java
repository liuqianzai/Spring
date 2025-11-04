package com.example.spring.utils;

import java.util.HashMap;
import java.util.Map;

    // 统一返回结果的类
    public class Result {
        private Boolean success;
        private Integer code;
        private String message;
        private Map<String, Object> data = new HashMap<>();

        public Boolean getSuccess() {
            return success;
        }

        public void setSuccess(Boolean success) {
            this.success = success;
        }

        public Integer getCode() {
            return code;
        }

        public void setCode(Integer code) {
            this.code = code;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public Map<String, Object> getData() {
            return data;
        }

        public void setData(Map<String, Object> data) {
            this.data = data;
        }

        // 通常会添加静态工具方法用于快速构建结果（示例）
        public static Result success() {
            Result result = new Result();
            result.setSuccess(true);
            result.setCode(20000); // 假设200为成功状态码
            result.setMessage("操作成功");
            return result;
        }

        public static Result error() {
            Result result = new Result();
            result.setSuccess(false);
            result.setCode(50000); // 假设500为错误状态码
            result.setMessage("操作失败");
            return result;
        }

        // 链式添加数据的方法（示例）
        public Result data(String key, Object value) {
            this.data.put(key, value);
            return this;
        }
    }


