package com.wawu.common.property;


import lombok.Data;


/**
 * 登录的JWT令牌设置
 */
@Data
public class JwtProperties {

    private String secretKey;
    private long ttl;//有效时间
//    private String tokenName;
        //这个在这个项目中没用，他在购物端都是作为请求参数传入的

}
