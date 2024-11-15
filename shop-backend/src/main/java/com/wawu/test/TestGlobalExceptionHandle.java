package com.wawu.test;

import com.wawu.common.annotation.controller.globalExceptionHandle.ExceptionHandler;
import com.wawu.common.annotation.controller.globalExceptionHandle.RestControllerAdvice;
import com.wawu.common.exception.test.TestException;
import com.wawu.common.result.Result;



/**
 * 全局异常处理器
 */
//@RestControllerAdvice//想测试把这个注解解开注释
public class TestGlobalExceptionHandle {
    @ExceptionHandler(TestException.class)
    public Result testRestControllerAdvice(TestException e){
        System.out.println(e.getMessage());
        return Result.error(e.getMessage());
    }
    @ExceptionHandler
    public Result testRestControllerAdviceWithNoAnnotationValue(TestException e){
        System.out.println(e.getMessage());
        return Result.error(e.getMessage());
    }
}
