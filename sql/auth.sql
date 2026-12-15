use pl41;

DROP TABLE IF EXISTS `user`;
create table user
(
    uuid            varchar(64)                               not null comment '用户 ID' primary key,
    username        varchar(30)                               not null comment '用户账号',
    nickname        varchar(30)                               not null comment '用户昵称',
    email           varchar(50)     default ''                null comment '用户邮箱',
    phone           varchar(20)     default ''                null comment '手机号码',
    avatar          varchar(100)    default ''                null comment '头像地址',
    password        varchar(100)    default ''                not null comment '密码',
    pwd_update_date datetime                                  null comment '密码最后更新时间',
    login_ip        varchar(128)    default ''                null comment '最后登录IP',
    login_date      datetime                                  null comment '最后登录时间',
    remark          varchar(500)                              null comment '备注',
    user_role_uuid  varchar(64)     default '00'              not null comment '用户角色',
    entity_uuid     varchar(64)     default '00'              not null comment '实名主体',
    status          enum ('1', '0') default '1'               not null comment '账号状态（1正常 / 0停用）',
    status_time     datetime        default CURRENT_TIMESTAMP not null comment '状态变更时间',
    del_flag        enum ('1', '0') default '1'               not null comment '删除标志（1正常 / 2删除）',
    del_time        datetime                                  null comment '删除时间',
    create_by       varchar(64)     default ''                not null comment '创建者',
    create_time     datetime        default CURRENT_TIMESTAMP not null comment '创建时间',
    update_by       varchar(64)     default ''                not null comment '更新者',
    update_time     datetime        default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    constraint phone unique (phone),
    constraint username unique (username)
) comment '用户信息表';
INSERT INTO user (uuid, username, nickname, password, pwd_update_date, user_role_uuid, entity_uuid, create_by,
                  create_time, update_by, update_time)
VALUES (REPEAT('0', 18), 'sysadmin', '系统管理员', '1234567890', CURRENT_TIMESTAMP, REPEAT('0', 18), REPEAT('0', 18),
        REPEAT('0', 18), CURRENT_TIMESTAMP, REPEAT('0', 18), CURRENT_TIMESTAMP);

DROP TABLE IF EXISTS `role`;
create table role
(
    uuid          varchar(64)                              not null comment '角色 ID' primary key,
    role_name_val varchar(30)                              not null comment '角色_中文',
    role_name_key varchar(30)                              not null comment '角色_英文',
    -- base
    status        enum ('1','0') default '1'               not null comment '账号状态（1正常 / 0停用）',
    status_time   datetime       default CURRENT_TIMESTAMP not null comment '状态变更时间',
    del_flag      enum ('1','0') default '1'               not null comment '删除标志（1正常 / 2删除）',
    del_time      datetime                                 null comment '删除时间',
    create_by     varchar(64)    default ''                not null comment '创建者',
    create_time   datetime       default CURRENT_TIMESTAMP not null comment '创建时间',
    update_by     varchar(64)    default ''                not null comment '更新者',
    update_time   datetime       default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间'
) comment '角色信息表';
INSERT INTO role (uuid, role_name_val, role_name_key, status_time, create_by, create_time,
                  update_by, update_time)
values (REPEAT('0', 17) + '0', '系统管理员', 'SYS_ADMIN', CURRENT_TIMESTAMP, REPEAT('0', 18), CURRENT_TIMESTAMP,
        REPEAT('0', 18), CURRENT_TIMESTAMP),
       (REPEAT('0', 17) + '1', '系统用户', 'SYS_USER', CURRENT_TIMESTAMP, REPEAT('0', 18), CURRENT_TIMESTAMP,
        REPEAT('0', 18), CURRENT_TIMESTAMP),
       (REPEAT('0', 17) + '2', '主体管理员', 'ENTITY_ADMIN', CURRENT_TIMESTAMP, REPEAT('0', 18), CURRENT_TIMESTAMP,
        REPEAT('0', 18), CURRENT_TIMESTAMP),
       (REPEAT('0', 17) + '3', '主体用户', 'ENTITY_USER', CURRENT_TIMESTAMP, REPEAT('0', 18), CURRENT_TIMESTAMP,
        REPEAT('0', 18), CURRENT_TIMESTAMP),
       (REPEAT('0', 17) + '4', '访客用户', 'GUEST_USER', CURRENT_TIMESTAMP, REPEAT('0', 18), CURRENT_TIMESTAMP,
        REPEAT('0', 18), CURRENT_TIMESTAMP);

DROP TABLE IF EXISTS `entity`;
create table entity
(
    uuid            varchar(64)                                    not null comment '主体 ID' primary key,
    name            varchar(255)                                   not null comment '主体名',
    type            enum ('0', '1')      default '0'               not null comment '主体类型（自然人0/企业法人1）',
    code            varchar(18)                                    not null comment '自然人身份证号/企业法人社会统一信用代码',
    region_code     varchar(6)                                     null comment '行政区划代码',
    address         varchar(255)                                   null comment '详细地址',
    legal_represent varchar(255)                                   null comment '法定代表人/联系人',
    phone           varchar(128)                                   null comment '联系电话',
    email           varchar(255)                                   null comment '邮箱',
    verified        enum ('0', '1', '2') default '0'               not null comment '认证状态（待认证0/认证通过1/认证未通过2）',
    verified_time   datetime                                       null comment '认证时间',
    -- base
    status          enum ('1','0')       default '1'               not null comment '账号状态（1正常 / 0停用）',
    status_time     datetime             default CURRENT_TIMESTAMP not null comment '状态变更时间',
    del_flag        enum ('1','0')       default '1'               not null comment '删除标志（1正常 / 2删除）',
    del_time        datetime                                       null comment '删除时间',
    create_by       varchar(64)          default ''                not null comment '创建者',
    create_time     datetime             default CURRENT_TIMESTAMP not null comment '创建时间',
    update_by       varchar(64)          default ''                not null comment '更新者',
    update_time     datetime             default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间'
) comment '主体信息表';
INSERT INTO entity (uuid, name, type, code, legal_represent, verified, verified_time, status_time, create_by,
                    create_time, update_by, update_time)
VALUES (REPEAT('0', 18), '系统主体', '1', REPEAT('0', 18), '系统主体', '1', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        REPEAT('0', 18), CURRENT_TIMESTAMP, REPEAT('0', 18), CURRENT_TIMESTAMP)