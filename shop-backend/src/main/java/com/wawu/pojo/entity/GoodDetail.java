package com.wawu.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class GoodDetail {
    private Long id;            // 主键ID
    private Long goodsId;       // 商品ID
    private String specName;    // 商品规格名称
    private Integer stockNum;   // 库存数量
    private Float unitPrice;    // 单价
    private LocalDateTime updateTime;    // 更新时间
    private LocalDateTime createTime;    // 创建时间
}
