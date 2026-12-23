package com.bxom.pl41mysqlservice.dao;

import com.bxom.pl41mysqlservice.dao.provider.UserDaoProvider;
import com.bxom.pl41mysqlservice.module.User;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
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

    @SelectProvider(type = UserDaoProvider.class, method = "getUserLoginVOByUuid")
    @Results(id = "UserLoginVOMap", value = {
            // ===== UserVO 映射 =====
            @Result(property = "userInfo.uuid", column = "uUuid"),
            @Result(property = "userInfo.username", column = "uUsername"),
            @Result(property = "userInfo.nickname", column = "uNickname"),
            @Result(property = "userInfo.email", column = "uEmail"),
            @Result(property = "userInfo.phone", column = "uPhone"),
            @Result(property = "userInfo.avatar", column = "uAvatar"),
            @Result(property = "userInfo.password", column = "uPassword"),
            @Result(property = "userInfo.pwdUpdateDate", column = "uPwdUpdateDate"),
            @Result(property = "userInfo.loginIp", column = "uLoginIp"),
            @Result(property = "userInfo.loginDate", column = "uLoginDate"),
            @Result(property = "userInfo.remark", column = "uRemark"),
            @Result(property = "userInfo.userRoleUuid", column = "uUserRoleUuid"),
            @Result(property = "userInfo.entityUuid", column = "uEntityUuid"),
            @Result(property = "userInfo.status", column = "uStatus"),
            @Result(property = "userInfo.statusTime", column = "uStatusTime"),
            @Result(property = "userInfo.delFlag", column = "uDelFlag"),
            @Result(property = "userInfo.delTime", column = "uDelTime"),
            @Result(property = "userInfo.createBy", column = "uCreateBy"),
            @Result(property = "userInfo.createTime", column = "uCreateTime"),
            @Result(property = "userInfo.updateBy", column = "uUpdateBy"),
            @Result(property = "userInfo.updateTime", column = "uUpdateTime"),

            // ===== EntityVO 映射 =====
            @Result(property = "entityInfo.uuid", column = "eUuid"),
            @Result(property = "entityInfo.name", column = "eName"),
            @Result(property = "entityInfo.type", column = "eType"),
            @Result(property = "entityInfo.code", column = "eCode"),
            @Result(property = "entityInfo.regionCode", column = "eRegionCode"),
            @Result(property = "entityInfo.address", column = "eAddress"),
            @Result(property = "entityInfo.legalRepresent", column = "eLegalRepresent"),
            @Result(property = "entityInfo.phone", column = "ePhone"),
            @Result(property = "entityInfo.email", column = "eEmail"),
            @Result(property = "entityInfo.verified", column = "eVerified"),
            @Result(property = "entityInfo.verifiedTime", column = "eVerifiedTime"),
            @Result(property = "entityInfo.status", column = "eStatus"),
            @Result(property = "entityInfo.statusTime", column = "eStatusTime"),
            @Result(property = "entityInfo.delFlag", column = "eDelFlag"),
            @Result(property = "entityInfo.delTime", column = "eDelTime"),
            @Result(property = "entityInfo.createBy", column = "eCreateBy"),
            @Result(property = "entityInfo.createTime", column = "eCreateTime"),
            @Result(property = "entityInfo.updateBy", column = "eUpdateBy"),
            @Result(property = "entityInfo.updateTime", column = "eUpdateTime")
    })
    UserLoginVO getUserLoginVOByUuid(@Param("userUuid") String userUuid);
}
