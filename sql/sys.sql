use pl41;
DROP TABLE IF EXISTS `sys_oper_log`;
create table sys_oper_log
(
    uuid           varchar(64)                                                                       not null comment '日志 ID' primary key,
    title          varchar(255)                                            default ''                null comment '方法',
    operate_type   enum ('OTHER', 'INSERT', 'DELETE', 'UPDATE', 'SEARCH')  default 'OTHER'           not null comment '业务类型（OTHER其它/INSERT新增/UPDATE修改/DELETE删除/SEARCH查询）',
    func           varchar(255)                                            default ''                null comment '方法名称',
    request_method enum ('OTHER', 'GET', 'POST', 'PUT', 'DELETE', 'PATCH') default 'OTHER'           not null comment '请求方式',
    operator_type  enum ('1', '2')                                         default '1'               not null comment '操作类别（0其它/1web端用户/2移动端用户）',
    oper_url       varchar(255)                                            default ''                null comment '请求URL',
    oper_ip        varchar(128)                                            default ''                null comment '主机地址',
    oper_location  varchar(255)                                            default ''                null comment '操作地点',
    oper_param     varchar(2000)                                           default ''                null comment '请求参数',
    json_result    varchar(2000)                                           default ''                null comment '返回参数',
    error_msg      varchar(2000)                                           default ''                null comment '错误消息',
    cost_time      bigint                                                  default 0                 null comment '消耗时间',
    -- base
    status         enum ('1','0')                                          default '1'               not null comment '账号状态（1正常 / 0停用）',
    status_time    datetime                                                default CURRENT_TIMESTAMP not null comment '状态变更时间',
    del_flag       enum ('1','0')                                          default '1'               not null comment '删除标志（1正常 / 2删除）',
    del_time       datetime                                                                          null comment '删除时间',
    create_by      varchar(64)                                             default ''                not null comment '创建者',
    create_time    datetime                                                default CURRENT_TIMESTAMP not null comment '创建时间',
    update_by      varchar(64)                                             default ''                not null comment '更新者',
    update_time    datetime                                                default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间'
)
    comment '操作日志记录';