package com.wawu.pojo.vo.getGoodsMsg;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class getGoodsMsgVO {
    private int id;
    private String content;
    private int state;
    private String asker;
    private LocalDateTime time;

    private replyVO reply;
}
