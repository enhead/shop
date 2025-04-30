package com.wawu.pojo.vo.GetOrders;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetOrderVO {
    private Long id;
    private GetOrderUserVO user;
    private String goods;
    private String spec;
    private Integer num;
    private Double amount;
    private Integer state;
    private LocalDateTime time;

}
