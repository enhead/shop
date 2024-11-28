package com.wawu.pojo.entity;


import lombok.Data;

import java.time.LocalDateTime;


@Data
public class Message {
    private Long id;
    private Long userId;
    private Long goodsId;
    private String content;
    private int state;

    private LocalDateTime createtime;
}
