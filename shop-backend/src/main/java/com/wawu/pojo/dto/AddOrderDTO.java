package com.wawu.pojo.dto;


import lombok.Data;

@Data
public class AddOrderDTO {
    private double amount;
    private String goodsDetailId;
    private Long num;
    private int State;
    private String token;
}
