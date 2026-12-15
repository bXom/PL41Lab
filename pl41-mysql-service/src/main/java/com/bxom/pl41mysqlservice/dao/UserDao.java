package com.bxom.pl41mysqlservice.dao;

import com.bxom.pl41mysqlservice.dao.provider.UserDaoProvider;
import com.bxom.pl41mysqlservice.module.User;
import org.apache.ibatis.annotations.SelectProvider;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDao {
    /**
     * 查询 sysAdmin
     *
     * @return User - SysAdmin
     */
    @SelectProvider(type = UserDaoProvider.class, method = "getSysAdmin")
    User getSysAdmin();
}
