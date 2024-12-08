package com.wawu.pojo.vo;

import com.wawu.pojo.entity.Good;
import com.wawu.pojo.entity.GoodDetail;
import lombok.Data;

import java.util.List;

@Data
public class GetGoodsInfoByGoodsIdVO {
    private Good goods;
    private List<GoodDetail> specs;
}
