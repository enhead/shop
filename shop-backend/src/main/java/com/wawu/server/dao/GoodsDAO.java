package com.wawu.server.dao;

import com.wawu.common.annotation.IOC.component.Repository;
import com.wawu.common.utils.SQLBuilder.SelectSQLBuilder;
import com.wawu.common.utils.SQLExcutorUtil;
import com.wawu.pojo.entity.Good;

import java.sql.SQLException;
import java.util.List;

@Repository
public class GoodsDAO {
    /**
     * 动态条件查询商品列表
     * @param goodQuery
     * @return
     * @throws SQLException
     */
    public List<Good> getGoods(Good goodQuery) throws SQLException {
        SelectSQLBuilder selectSqlBuilder =new SelectSQLBuilder("goods")
                .addDynamicCondition("typeId","=", goodQuery.getTypeId())
                .addDynamicCondition("id","=",goodQuery.getId())
                .addDynamicCondition("name","LIKE", goodQuery.getName())
                .addOrderBy("createtime","DESC");
        return SQLExcutorUtil.queryList(selectSqlBuilder.getSQL(),Good.class, selectSqlBuilder.getParams());
    }
    /**
     * 根据类型动态获取商品基础信息(动态sql)(后续可以作废了，用类封装版)
     * @param typeId
     * @return
     * @throws SQLException
     */
    public List<Good> getGoodsByType(Long typeId) throws SQLException {
        SelectSQLBuilder selectSqlBuilder =new SelectSQLBuilder("goods")
                .addDynamicCondition("typeId","=", typeId)
                .addOrderBy("createtime","DESC");
//        System.out.println(sqlBuilder.getSQL());
        return SQLExcutorUtil.queryList(selectSqlBuilder.getSQL(),Good.class, selectSqlBuilder.getParams());
    }

    //获取商品资料
    public List<Good> getGoodsById(Long id) throws SQLException {
        SelectSQLBuilder sqlBuilder=new SelectSQLBuilder("goods")
                .addDynamicCondition("id","=", id)
                .addOrderBy("createtime","DESC");
        return SQLExcutorUtil.queryList(sqlBuilder.getSQL(),Good.class,sqlBuilder.getParams());
    }

//    //获取商品描述
//    public String getDescriptionById(Long id) throws SQLException {
//        String sql="SELECT desc FROM goods WHERE id = ? LIMIT 1";
//        return SQLExcutorUtil.queryScalar(sql,String.class,id);
//    }

    //搜索商品
    public List<Good> searchGoods(String keyword) throws SQLException {
        SelectSQLBuilder sqlBuilder=new SelectSQLBuilder("goods")
                .addDynamicCondition("name","LIKE", keyword)
                .addOrderBy("createtime","DESC");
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
