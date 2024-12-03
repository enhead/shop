package com.wawu.pojo.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Good {
    private Long id;            // 商品ID
    private String name;           // 商品名称
    private String img;            // 商品图片
    private Long typeId;        // 商品类型ID
    private LocalDateTime createtime;     // 商品创建时间
    private LocalDateTime updatetime;
    private String desc;
}
