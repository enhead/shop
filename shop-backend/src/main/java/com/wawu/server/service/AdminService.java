package com.wawu.server.service;

import com.wawu.common.annotation.IOC.Autowired;
import com.wawu.common.annotation.IOC.component.Service;
import com.wawu.pojo.entity.GoodType;
import com.wawu.server.dao.GoodTypesDAO;

import java.sql.SQLException;
import java.util.List;

/**
 * 处理管理员的服务
 */
@Service
public class AdminService {
    @Autowired
    GoodTypesDAO goodTypesDAO;
    public List<GoodType> getGoodTypes() throws SQLException {
        return goodTypesDAO.getGoodTypes();
    }

}
