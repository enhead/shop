package com.wawu.pojo.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserVO {
    private Long id;
    private String email;
    private String nickname;
    private Integer sex;  // 使用 Integer 类型来表示性别
    private String recipient;
    private String address;
    private String phone;
}
