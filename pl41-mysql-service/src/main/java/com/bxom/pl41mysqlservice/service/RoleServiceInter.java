package com.bxom.pl41mysqlservice.service;

import com.bxom.pl41mysqlservice.module.Role;

import java.util.List;

public interface RoleServiceInter {
    List<Role> getRoleByNameKey(List<String> nameKeyList);
}
