package com.wawu.pojo.entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Comment {
    private Long id;

    private User user;

    private int score;
//    @JsonProperty("comment")//TODO 探究下这里是否有问题？
    //尽量别用这种这样可能会一次性
    private String content;//comment
//    @JsonProperty("time")
    private LocalDateTime createTime;
    private String specName;

    private Long userId;
    private Long goodsId;
    private Long goodsDetailId;
    private Long orderId;

}
