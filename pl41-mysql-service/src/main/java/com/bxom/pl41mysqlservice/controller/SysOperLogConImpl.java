package com.bxom.pl41mysqlservice.controller;

import com.bxom.pl41mysqlservice.module.SysOperLog;
import com.bxom.pl41mysqlservice.service.SysOperLogServiceImpl;
import com.bxom.pl41utils.annotation.UserPermAnno;
import com.bxom.pl41utils.enums.FuncEmitSource;
import com.bxom.pl41utils.enums.FuncPermType;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sys/oper/log")
public class SysOperLogConImpl implements SysOperLogConInter {
    private final SysOperLogServiceImpl sysOperLogServiceImpl;

    @Override
    @UserPermAnno(funcPermType = FuncPermType.GUEST_USER, emitSource = FuncEmitSource.FEIGN_API)
    @PostMapping(value = "")
    public SysOperLog insert(@RequestBody SysOperLog sysOperLog) {
        return sysOperLogServiceImpl.insert(sysOperLog);
    }
}
