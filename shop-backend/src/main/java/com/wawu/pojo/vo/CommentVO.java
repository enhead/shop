package com.wawu.pojo.vo;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.wawu.pojo.entity.Comment;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;


@Data
public class CommentVO {

    @JsonProperty("rate")
    private int score;

    private List<Comment> commentList;



}
