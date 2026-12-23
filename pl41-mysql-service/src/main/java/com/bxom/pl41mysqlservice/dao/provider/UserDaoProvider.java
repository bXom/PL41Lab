package com.bxom.pl41mysqlservice.dao.provider;

import org.apache.ibatis.jdbc.SQL;

import java.util.Map;

public class UserDaoProvider {
    public String getSysAdmin() {
        SQL sql = new SQL();
        sql.SELECT("*");
        sql.FROM("user");
        sql.LEFT_OUTER_JOIN(" role on role.uuid = user.user_role_uuid ");
        sql.WHERE(" role.role_name_key = 'SYS_ADMIN' ");
        return sql.toString();
    }

    public String getUserLoginVOByUuid(Map<String, Object> params) {
        SQL sql = new SQL();
        sql.SELECT("u.uuid            AS uUuid",
                "u.username          AS uUsername",
                "u.nickname          AS uNickname",
                "u.email             AS uEmail",
                "u.phone             AS uPhone",
                "u.avatar            AS uAvatar",
                "u.password          AS uPassword",
                "u.pwd_update_date   AS uPwdUpdateDate",
                "u.login_ip          AS uLoginIp",
                "u.login_date        AS uLoginDate",
                "u.remark            AS uRemark",
                "u.user_role_uuid    AS uUserRoleUuid",
                "u.entity_uuid       AS uEntityUuid",
                "u.status            AS uStatus",
                "u.status_time       AS uStatusTime",
                "u.del_flag          AS uDelFlag",
                "u.del_time          AS uDelTime",
                "u.create_by         AS uCreateBy",
                "u.create_time       AS uCreateTime",
                "u.update_by         AS uUpdateBy",
                "u.update_time       AS uUpdateTime",

                "e.uuid              AS eUuid",
                "e.name              AS eName",
                "e.type              AS eType",
                "e.code              AS eCode",
                "e.region_code       AS eRegionCode",
                "e.address           AS eAddress",
                "e.legal_represent   AS eLegalRepresent",
                "e.phone             AS ePhone",
                "e.email             AS eEmail",
                "e.verified          AS eVerified",
                "e.verified_time     AS eVerifiedTime",
                "e.status            AS eStatus",
                "e.status_time       AS eStatusTime",
                "e.del_flag          AS eDelFlag",
                "e.del_time          AS eDelTime",
                "e.create_by         AS eCreateBy",
                "e.create_time       AS eCreateTime",
                "e.update_by         AS eUpdateBy",
                "e.update_time       AS eUpdateTime");
        sql.FROM("user u");
        sql.LEFT_OUTER_JOIN(" entity e on e.uuid = u.entity_uuid ");
        sql.WHERE(" u.uuid = #{userUuid} ");
        return sql.toString();
    }
}
