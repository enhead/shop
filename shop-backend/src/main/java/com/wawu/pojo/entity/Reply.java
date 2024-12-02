package com.wawu.pojo.entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class Reply {
    private Long id;
    private Long messageId;
    private String content;

//    @JsonProperty("time")
    private LocalDateTime createTime;
}
