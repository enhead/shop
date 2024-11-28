package com.wawu.pojo.dto;

import lombok.Data;

//购物车的小卡片，对应/api/mall/settleAccounts
//这对应的是商品
@Data
public class CartDTO {
    private String id;//订单id
    private Integer goodsNum;//商品个数
    private Double amount;//花费
}
