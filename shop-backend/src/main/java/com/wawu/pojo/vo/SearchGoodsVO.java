package com.wawu.pojo.vo;


import lombok.Data;

@Data
public class SearchGoodsVO {
    private Long id;
    private String name;
    private String img;
    private String price;
    private Long typeId;
}
