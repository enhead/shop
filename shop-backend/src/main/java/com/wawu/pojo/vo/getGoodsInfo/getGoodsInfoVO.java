package com.wawu.pojo.vo.getGoodsInfo;


import lombok.Data;

import java.util.List;

@Data
public class getGoodsInfoVO {
    private String img;
    private String name;
    private String desc;
    private Long typeId;

    private List<goodsDetailsVO> specs;

}
