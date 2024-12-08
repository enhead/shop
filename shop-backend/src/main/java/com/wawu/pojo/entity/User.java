package com.wawu.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    private Long id;
    private String email;
    private String pwd;
    private String nickname;
    private String headimg;
    private Integer sex;  // 使用 Integer 类型来表示性别
    private String recipient;
    private String address;
    private String phone;
    private LocalDateTime updatetime;
    private LocalDateTime createtime;
}
