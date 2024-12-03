package com.wawu.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * Order 类，表示订单信息。
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    private Long id;                    // 订单ID
    private Long userId;                // 用户ID
    private Long goodsDetailId;         // 商品详情ID
    private Integer goodsNum;           // 商品数量
    private Double amount;               // 总金额
    private Integer state;              // 订单状态(0:待付款（购物车）；1：待发货；2：已发货；3：已完成)
    private LocalDateTime updateTime;   // 更新时间
    private LocalDateTime createTime;   // 创建时间


    // 订单状态常量
    public static final int STATE_PENDING_PAYMENT = 0;  // 待付款|购物车
    public static final int STATE_PENDING_SHIPMENT = 1; // 待发货
    public static final int STATE_SHIPPED = 2;          // 已发货
    public static final int STATE_COMPLETED = 3;        // 已完成
}
