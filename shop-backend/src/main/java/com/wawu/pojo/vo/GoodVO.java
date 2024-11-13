package com.wawu.pojo.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GoodVO {
    private Integer id;            // 商品ID
    private String name;           // 商品名称
    private String img;            // 商品图片
    private Integer typeId;        // 商品类型ID
    private String createtime;     // 商品创建时间

    private Float price;    // 单价
}
