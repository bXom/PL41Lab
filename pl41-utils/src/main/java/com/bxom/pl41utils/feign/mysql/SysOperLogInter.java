package com.bxom.pl41utils.feign.mysql;

import com.bxom.pl41utils.models.SysOperLog;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Component
@FeignClient(name = "pl41-mysql-service", url = "${pl41.mysql-service.url}", contextId = "mysql-sys-oper-log", path = "/sys/oper/log")
public interface SysOperLogInter {
    /**
     * 新增日志信息 SysOperLog
     *
     * @param sysOperLog 日志信息
     * @return 新增结果
     */
    @PostMapping(value = "")
    SysOperLog insert(@RequestBody SysOperLog sysOperLog);
}
