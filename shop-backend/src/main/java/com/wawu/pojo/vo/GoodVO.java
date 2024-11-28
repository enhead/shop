package com.wawu.pojo.vo;

import com.wawu.pojo.entity.GoodDetail;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class GoodVO {
    private Integer id;            // 商品ID
    private String name;           // 商品名称
    private String img;            // 商品图片
    private Integer typeId;        // 商品类型ID
    private String createtime;     // 商品创建时间
    private String desc;

    private List<GoodDetail> specs;



    private Float price;    // 单价
}
