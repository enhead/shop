package com.wawu.server.dao;

import com.wawu.common.annotation.IOC.component.Repository;
import com.wawu.common.utils.SQLBuilder;
import com.wawu.common.utils.SQLExcutorUtil;
import com.wawu.pojo.entity.Good;

import java.sql.SQLException;
import java.util.List;

@Repository
public class GoodsDAO {
    /**
     * 根据类型动态获取商品基础信息(动态sql)
     * @param typeId
     * @return
     * @throws SQLException
     */
    public List<Good> getGoodsByType(Long typeId) throws SQLException {
        SQLBuilder sqlBuilder=new SQLBuilder("goods")
                .addCondition("typeId","=", typeId)
                .addOrderBy("createtime","DESC");
//        System.out.println(sqlBuilder.getSQL());
        return SQLExcutorUtil.queryList(sqlBuilder.getSQL(),Good.class,sqlBuilder.getParams());
    }



    //做个测试
    public static void main(String[] args) throws SQLException {
        GoodsDAO goodsDAO =new GoodsDAO();
        List<Good> goodsByType = goodsDAO.getGoodsByType(null);
        System.out.println(goodsByType);

        goodsByType = goodsDAO.getGoodsByType(1L);
        System.out.println(goodsByType);
    }

}
