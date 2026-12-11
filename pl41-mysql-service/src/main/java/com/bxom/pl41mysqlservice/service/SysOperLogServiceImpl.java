package com.bxom.pl41mysqlservice.service;

import com.bxom.pl41mysqlservice.mapper.SysOperLogMapper;
import com.bxom.pl41mysqlservice.module.SysOperLog;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SysOperLogServiceImpl implements SysOperLogServiceInter {
    private final SysOperLogMapper sysOperLogMapper;

    @Override
    public SysOperLog insert(SysOperLog sysOperLog) {
        sysOperLogMapper.insertSelective(sysOperLog);
        return sysOperLogMapper.selectByPrimaryKey(sysOperLog.getUuid());
    }
}
