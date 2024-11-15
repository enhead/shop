package com.wawu.server.controller;

import com.wawu.common.annotation.IOC.Autowired;
import com.wawu.common.annotation.IOC.component.RestController;
import com.wawu.common.annotation.controller.mapping.GetMapping;
import com.wawu.common.annotation.controller.mapping.RequestMapping;
import com.wawu.common.result.Result;
import com.wawu.pojo.entity.GoodType;
import com.wawu.server.service.AdminService;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @Autowired
    AdminService adminService;

    @GetMapping("/getType")
    public Result<List<GoodType>> getGoodTypes() throws SQLException {
        return Result.success(adminService.getGoodTypes());
    }
}
