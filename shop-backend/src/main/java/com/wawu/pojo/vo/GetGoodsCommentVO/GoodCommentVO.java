package com.wawu.pojo.vo.GetGoodsCommentVO;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.wawu.pojo.entity.Comment;
import lombok.Data;

import java.util.List;


@Data
public class GoodCommentVO {
    private double rate;//均分=sum(评论评分)/总评论
    private List<CommentVO> commentList;
}
