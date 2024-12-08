package com.wawu.common.property;


public class DatasourceProperty {
    public final static String USERNAME="root";
    public final static String PASSWORD="lin1234567";
    public final static String URL="jdbc:mysql://localhost:3306/mall";//这里包含连接的数据库
    public final static String DRIVER_CLASS_NAME="com.mysql.cj.jdbc.Driver";
    //这里其实应该可以包含连接池的其他配置，但是这里不需要
//        dataSource.setInitialSize(5);
//        dataSource.setMinIdle(5);
//        dataSource.setMaxActive(20);
//        dataSource.setMaxWait(60000);
//        dataSource.setTimeBetweenEvictionRunsMillis(60000);
//        dataSource.setMinEvictableIdleTimeMillis(300000);
//        dataSource.setValidationQuery("SELECT 1");
//        dataSource.setTestWhileIdle(true);
//        dataSource.setTestOnBorrow(false);
//        dataSource.setTestOnReturn(false);
}
