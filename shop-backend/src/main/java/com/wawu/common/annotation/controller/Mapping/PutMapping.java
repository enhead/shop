package com.wawu.common.annotation.controller.Mapping;


import com.wawu.common.enumeration.RequestMethodEnum;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@RequestMapping(method = RequestMethodEnum.PUT)
public @interface PutMapping {
    String[] value() default {};
}
