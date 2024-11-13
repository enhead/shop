package com.wawu.server.controller.test;

import com.wawu.common.annotation.IOC.Autowired;
import com.wawu.common.annotation.IOC.component.RestController;
import com.wawu.common.annotation.controller.Mapping.GetMapping;
import com.wawu.common.annotation.controller.Mapping.PostMapping;
import com.wawu.common.annotation.controller.Mapping.RequestMapping;
import com.wawu.common.annotation.controller.parameter.RequestBody;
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

}
