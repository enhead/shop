package com.wawu.pojo.vo.getGoodsMsg;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class replyVO {
    private Long id;
    private String content;
    private LocalDateTime time;
}
