package com.bxom.pl41mysqlservice.service;

import com.bxom.pl41mysqlservice.mapper.UserMapper;
import com.bxom.pl41mysqlservice.module.User;
import com.bxom.pl41mysqlservice.module.UserExample;
import com.bxom.pl41utils.exception.ServiceException;
import com.bxom.pl41utils.exception.user.UserPasswordNotMatchException;
import com.bxom.pl41utils.models.dto.UserLoginDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserServiceInter {
    private final UserMapper userMapper;

    @Override
    public User loginByAccount(UserLoginDTO user) {
        UserExample example = new UserExample();
        example.createCriteria().andUsernameEqualTo(user.getUsername())
                .andPasswordEqualTo(user.getPassword());
        List<User> userList = searchByExample(example);
        if (userList.isEmpty()) {
            throw new UserPasswordNotMatchException(user.getUsername(), user.getPassword());
        } else if (userList.size() != 1) {
            throw new ServiceException();
        }
        return userList.get(0);
    }

    // TODO: check verifyCode
    @Override
    public User loginByPhone(UserLoginDTO user) {
        UserExample example = new UserExample();
        example.createCriteria().andPhoneEqualTo(user.getPhone());
        List<User> userList = searchByExample(example);
        if (userList.isEmpty()) {
            throw new UserPasswordNotMatchException(user.getPhone(), user.getPassword());
        } else if (userList.size() != 1) {
            throw new ServiceException();
        }
        return updateUserLoginRecord(userList.get(0).getUuid());
    }

    @Override
    public List<User> searchByExample(UserExample example) {
        return userMapper.selectByExample(example);
    }

    @Override
    public User updateUserLoginRecord(String uuid) {
        int updateSize = userMapper.updateByPrimaryKeySelective(
                new User().withUuid(uuid).withLoginDate(new Date()));
        if (updateSize != 1) throw new ServiceException();
        return userMapper.selectByPrimaryKey(uuid);
    }
}
