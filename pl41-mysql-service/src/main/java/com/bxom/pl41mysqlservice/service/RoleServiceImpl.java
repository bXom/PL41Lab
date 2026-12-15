package com.bxom.pl41mysqlservice.service;

import com.bxom.pl41mysqlservice.mapper.RoleMapper;
import com.bxom.pl41mysqlservice.module.Role;
import com.bxom.pl41mysqlservice.module.RoleExample;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleServiceInter {
    private final RoleMapper roleMapper;

    @Override
    public Role getRoleByNameKey(String nameKey) {
        RoleExample roleExample = new RoleExample();
        roleExample.createCriteria().andRoleNameKeyEqualTo(nameKey);
        List<Role> resultList = roleMapper.selectByExample(roleExample);
        if (resultList.isEmpty()) return null;
        return resultList.get(0);
    }
}
