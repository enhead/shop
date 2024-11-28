package com.wawu.pojo.vo.OrderVO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 订单中的商品信息
 * （懒得折腾了，直接取这个名字了）
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Goods {
    private String id;              // 商品ID
    private String name;            // 商品名称
    private String img;             // 商品图片
    private String goodsDetailId;   // 商品详情id
    private String spec;            // 商品规格名称(商品选项)
    private Double unitPrice;       // 价格
}
