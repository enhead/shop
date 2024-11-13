package com.wawu.common.annotation.controller.Mapping;


import com.wawu.common.enumeration.RequestMethodEnum;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// 请求映射注解（支持GET、POST等方法）
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface RequestMapping {
    String[] value() default {};  // 父路径，放在类上
    RequestMethodEnum[] method() default{};// 支持定义 HTTP 请求方法，默认为所有请求方法
}
