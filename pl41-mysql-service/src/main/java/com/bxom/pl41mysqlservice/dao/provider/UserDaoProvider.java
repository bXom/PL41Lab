package com.bxom.pl41mysqlservice.dao.provider;

import org.apache.ibatis.jdbc.SQL;

public class UserDaoProvider {
    public String getSysAdmin() {
        SQL sql = new SQL();
        sql.SELECT("*");
        sql.FROM("user");
        sql.LEFT_OUTER_JOIN(" role on role.uuid = user.user_role_uuid ");
        sql.WHERE(" role.role_name_key = 'SYS_ADMIN' ");
        return sql.toString();
    }
}