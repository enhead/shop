package com.wawu.pojo.entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class Comment {
    private Long id;

    private User user;

    private int score;
    @JsonProperty("comment")
    private String content;//comment
    @JsonProperty("time")
    private LocalDateTime createTime;

    private String specName;



    private Long userId;
    private Long goodsId;
    private Long goodsDetailId;
    private Long orderId;

}
