package com.wawu.common.annotation.controller.mapping;

import com.wawu.common.enumeration.RequestMethodEnum;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@RequestMapping(method = RequestMethodEnum.OPTIONS)
public @interface OptionsMapping {
    String[] value() default {};//子路径
}
