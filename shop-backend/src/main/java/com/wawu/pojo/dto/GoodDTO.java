package com.wawu.pojo.dto;

import com.wawu.pojo.entity.Good;
import com.wawu.pojo.entity.GoodDetail;
import lombok.Data;

import java.util.List;

@Data
public class GoodDTO {
    private String id;
    private String name;
    private String typeId;
    private String img;
    private String desc;
    List<GoodDetail> specList;//规格

}
