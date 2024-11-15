package com.wawu.common.annotation.controller.mapping;





import com.wawu.common.enumeration.RequestMethodEnum;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// GET、POST、PUT等请求方式的注解
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@RequestMapping(method = RequestMethodEnum.DELETE)
public @interface DeleteMapping {
    String[] value() default {};//子路径
}
