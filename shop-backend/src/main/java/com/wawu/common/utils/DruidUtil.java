package com.wawu.common.utils;

import com.alibaba.druid.pool.DruidDataSource;
import com.wawu.common.property.DatasourceProperty;

import java.sql.Connection;
import java.sql.SQLException;

public class DruidUtil {
    private static DruidDataSource dataSource;
    static {
        dataSource=new DruidDataSource();
        dataSource.setUrl(DatasourceProperty.URL);
        dataSource.setDriverClassName(DatasourceProperty.DRIVER_CLASS_NAME);
        dataSource.setUsername(DatasourceProperty.USERNAME);
        dataSource.setPassword(DatasourceProperty.PASSWORD);

        //其他配置参数
        dataSource.setInitialSize(5); // 初始化连接数
        dataSource.setMinIdle(5); // 最小空闲连接数
        dataSource.setMaxActive(20); // 最大活动连接数
        dataSource.setMaxWait(60000); // 最大等待时间
        dataSource.setValidationQuery("SELECT 1"); // 连接校验查询
    }
    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}
