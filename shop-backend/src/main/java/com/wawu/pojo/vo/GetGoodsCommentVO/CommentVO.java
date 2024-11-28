package com.wawu.pojo.vo.GetGoodsCommentVO;

import com.wawu.pojo.entity.User;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CommentVO {
    private Long id;
    private UserVO user;
    private int score;
    private String comment;
    private LocalDateTime time;
    private String specName;
}
