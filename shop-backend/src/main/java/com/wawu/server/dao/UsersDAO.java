package com.wawu.server.dao;

import com.wawu.common.annotation.IOC.component.Repository;
import com.wawu.common.utils.SQLBuilder.SelectSQLBuilder;
import com.wawu.common.utils.SQLExcutorUtil;
import com.wawu.pojo.entity.User;

import java.sql.SQLException;

@Repository
public class UsersDAO {
    /**
     * 条件查询用户(现在只是用邮箱查)
     * @param userQuery
     * @return
     */
    public User getUser(User userQuery) throws SQLException {
        SelectSQLBuilder selectSqlBuilder =new SelectSQLBuilder("users")
                .addDynamicCondition("email","=", userQuery.getEmail());
        User user = SQLExcutorUtil.querySingle(selectSqlBuilder.getSQL(), User.class, selectSqlBuilder.getParams());
        return user;
    }


    //获取nickname
    public String getNickNameById(Long Id) throws SQLException {
        String sql="SELECT nickname FROM users WHERE id = ? LIMIT 1";
        return SQLExcutorUtil.queryScalar(sql,String.class,Id);
    }

    public User getUserById(Long Id) throws SQLException {
        SelectSQLBuilder sqlBuilder=new SelectSQLBuilder("users")
                .addDynamicCondition("id","=",Id);
        return SQLExcutorUtil.querySingle(sqlBuilder.getSQL(), User.class, sqlBuilder.getParams());
    }


    public static void main(String[] args) throws SQLException {
        UsersDAO usersDAO=new UsersDAO();
        User userQuery=new User();
        userQuery.setEmail("2790440179");

        User user = usersDAO.getUser(userQuery);
        System.out.println(user);
    }
}
