package com.wawu.common.utils;

import java.util.ArrayList;
import java.util.List;

public class SQLBuilder {
    private StringBuilder sql;
    private List<Object> params;

    public SQLBuilder(String tableName) {
        sql = new StringBuilder("SELECT * FROM ").append(tableName).append(" WHERE 1=1");
        params = new ArrayList<>();
    }

    // 添加普通条件（如果值为空则跳过）
    public SQLBuilder addCondition(String fieldName, String operator, Object value) {
        if (value != null) { // 只有当值不为空时才添加
            sql.append(" AND ").append(fieldName).append(" ").append(operator).append(" ?");
            if ("LIKE".equalsIgnoreCase(operator)) {
                params.add("%" + value + "%");
            } else {
                params.add(value);
            }
        }
        return this;
    }

    // 支持 IN 条件
    public SQLBuilder addInCondition(String fieldName, List<?> values) {
        if (values != null && !values.isEmpty()) { // 只有在值不为空时才添加
            sql.append(" AND ").append(fieldName).append(" IN (");
            for (int i = 0; i < values.size(); i++) {
                sql.append("?");
                if (i < values.size() - 1) sql.append(", ");
            }
            sql.append(")");
            params.addAll(values);
        }
        return this;
    }

    // 支持 BETWEEN 条件
    public SQLBuilder addBetweenCondition(String fieldName, Object start, Object end) {
        if (start != null && end != null) { // 只有在开始和结束都不为空时才添加
            sql.append(" AND ").append(fieldName).append(" BETWEEN ? AND ?");
            params.add(start);
            params.add(end);
        }
        return this;
    }

    // 添加排序
    public SQLBuilder addOrderBy(String sortField, String sortOrder) {
        if (sortField != null && !sortField.isEmpty()) {
            sql.append(" ORDER BY ").append(sortField).append(" ").append(sortOrder);
        }
        return this;
    }

    // 返回生成的 SQL 语句
    public String getSQL() {
        return sql.toString();
    }

    // 返回参数列表
    public Object[] getParams() {
        return params.toArray();
    }
}
