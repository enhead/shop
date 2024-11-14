package com.wawu.common.property;


import lombok.Data;


/**
 * 登录的JWT令牌设置
 */
@Data
public class JwtProperties {

    public static final String secretKey="wawu";
    public static final long ttl=72000000;//有效时间
//    private String tokenName;
        //这个在这个项目中没用，他在购物端都是作为请求参数传入的

}
