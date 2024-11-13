package com.wawu.pojo.entity;


import lombok.Data;

import java.math.BigDecimal;

@Data
public class Good {
    private Long id;            // 商品ID
    private String name;           // 商品名称
    private String img;            // 商品图片
    private Integer typeId;        // 商品类型ID
    private String createtime;     // 商品创建时间

}
