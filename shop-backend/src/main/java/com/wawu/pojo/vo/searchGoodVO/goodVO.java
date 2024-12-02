package com.wawu.pojo.vo.searchGoodVO;


import com.wawu.pojo.vo.GoodVO;
import lombok.Data;

@Data
public class goodVO {
    private long id;
    private String img;
    private String name;
    private double price;
    private Long typeId;
}
