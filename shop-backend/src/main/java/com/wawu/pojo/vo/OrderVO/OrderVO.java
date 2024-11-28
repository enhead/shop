package com.wawu.pojo.vo.OrderVO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderVO {
    private String id;          //订单id
    private Goods goods;        //商品信息
    private Integer goodsNum;       //商品个数
    private Double amount;      //实际价格？
    private Integer state;          //订单状态
    private String createtime;  //创建时间

    private Boolean hasComment; //是否评论
}
