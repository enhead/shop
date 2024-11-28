package com.wawu.pojo.vo;

import com.wawu.pojo.entity.Reply;
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class MessageVO {
    private Long id;
    private String content;
    private int state;
    private LocalDateTime createtime;

    private String asker;

    private Reply reply;

}
