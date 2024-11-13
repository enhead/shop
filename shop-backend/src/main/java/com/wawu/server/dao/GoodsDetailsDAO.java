package com.wawu.server.dao;

import com.wawu.common.annotation.IOC.component.Repository;
import com.wawu.common.utils.SQLBuilder;
import com.wawu.common.utils.SQLExcutorUtil;
import com.wawu.pojo.entity.GoodDetail;

import java.sql.SQLException;

@Repository
public class GoodsDetailsDAO {
    public GoodDetail getGoodDetailByGoodId(Long goodId) throws SQLException {
        SQLBuilder sqlBuilder=new SQLBuilder("goodsDetails")
                .addCondition("goodsId","=", goodId);
        System.out.println(sqlBuilder.getSQL());
        return SQLExcutorUtil.querySingle(sqlBuilder.getSQL(),GoodDetail.class,sqlBuilder.getParams());
    }

    /**
     * 根据商品获取单价
     * @param goodsId
     * @return
     * @throws SQLException
     */
    public float getPriceByGoodsId(Long goodsId) throws SQLException {
        String sql="SELECT unitPrice FROM goodsDetails WHERE goodsId = ? LIMIT 1";
        return SQLExcutorUtil.queryScalar(sql,Float.class,goodsId);
    }

    public static void main(String[] args) throws SQLException {
        GoodsDetailsDAO goodsDetailsDAO=new GoodsDetailsDAO();
//        GoodDetail goodDetailByGoodId = goodsDetailsDAO.getGoodDetailByGoodId(null);
//        System.out.println(goodDetailByGoodId);
//
//        goodDetailByGoodId = goodsDetailsDAO.getGoodDetailByGoodId(9L);
//        System.out.println(goodDetailByGoodId);

        float priceByGoodsId = goodsDetailsDAO.getPriceByGoodsId(10L);
        System.out.println(priceByGoodsId);

    }
}
