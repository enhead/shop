package com.wawu.server.controller.test;

import com.wawu.common.annotation.IOC.Autowired;
import com.wawu.common.annotation.IOC.component.RestController;
import com.wawu.common.annotation.controller.mapping.GetMapping;
import com.wawu.common.annotation.controller.mapping.PostMapping;
import com.wawu.common.annotation.controller.mapping.RequestMapping;
import com.wawu.common.annotation.controller.parameter.RequestBody;
import com.wawu.common.exception.LoginException;
import com.wawu.common.exception.test.TestException;
import com.wawu.common.result.Result;
import com.wawu.pojo.dto.LoginDTO;
import com.wawu.server.service.AdminService;

@RestController
@RequestMapping("/api/test")
public class TestController {
    @Autowired
    AdminService adminService;

    @GetMapping("/getAdminService")
    public String getAdminService(){
        return adminService.toString();
    }

    @PostMapping("")
    public String testRequestBody(@RequestBody LoginDTO loginDTO){
        return loginDTO.toString();
    }

    @GetMapping("/testExceptionHandle")
    public String testExceptionHandle(){
        throw new TestException("测试全局异常处理器");
    }
    @GetMapping("/testRestControllerAdviceWithNoAnnotationValue")
    public String testRestControllerAdviceWithNoAnnotationValue(){
        throw new TestException("测试全局异常处理器,但是注解中没有value值");
    }
    @GetMapping("/testGlobalException")
    public Result testGlobalException(){
        throw new LoginException("没有注册");
    }

}
