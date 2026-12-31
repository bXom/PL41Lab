package com.bxom.pl41mysqlservice.service;

import com.bxom.pl41mysqlservice.dao.UserDao;
import com.bxom.pl41mysqlservice.mapper.UserMapper;
import com.bxom.pl41mysqlservice.module.Role;
import com.bxom.pl41mysqlservice.module.User;
import com.bxom.pl41mysqlservice.module.UserExample;
import com.bxom.pl41utils.exception.ParametersException;
import com.bxom.pl41utils.exception.ServiceException;
import com.bxom.pl41utils.exception.auth.NotPermissionException;
import com.bxom.pl41utils.exception.user.UserNameExistException;
import com.bxom.pl41utils.exception.user.UserPasswordNotMatchException;
import com.bxom.pl41utils.exception.user.UserPhoneExistException;
import com.bxom.pl41utils.models.dto.UserLoginDTO;
import com.bxom.pl41utils.models.dto.UserRegisterGuestUserDTO;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import com.bxom.pl41utils.tools.StringTools;
import com.bxom.pl41utils.tools.TokenService;
import com.bxom.pl41utils.tools.uuid.IdTools;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import static com.bxom.pl41utils.enums.UserRoleNameKey.*;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserServiceInter {
    private final UserMapper userMapper;
    private final UserDao userDao;
    private final RoleServiceImpl roleServiceImpl;
    private final TokenService tokenService;

    @Override
    public User registerAsGuest(UserRegisterGuestUserDTO user) {
        // check username
        if (getByUsername(user.getUsername()) != null) {
            throw new UserNameExistException(user.getUsername().trim());
        }
        // check phone
        if (getByPhone(user.getPhone()) != null) {
            throw new UserPhoneExistException(user.getPhone().trim());
        }
        // init
        User insertVal = user.toUser(User.class);
        Date date = new Date();
        Role guestUserRole = roleServiceImpl.getRoleByNameKey(
                Collections.singletonList(GUEST_USER.name())).get(0);
        if (guestUserRole == null) throw new ServiceException();
        User sysAdmin = getSysAdmin();
        insertVal.withUuid(IdTools.simpleUUID()).withPwdUpdateDate(date)
                .withEntityUuid("-").withUserRoleUuid(guestUserRole.getUuid())
                .withCreateBy(sysAdmin.getUuid()).withUpdateBy(sysAdmin.getUuid());
        if (StringTools.isEmpty(insertVal.getNickname())) {
            insertVal.withNickname(insertVal.getUsername());
        }
        int insertSize = userMapper.insertSelective(insertVal);
        if (insertSize != 1) throw new ServiceException();
        return userMapper.selectByPrimaryKey(insertVal.getUuid());
    }

    @Override
    public UserLoginVO loginByAccount(UserLoginDTO user) {
        UserExample example = new UserExample();
        example.createCriteria().andUsernameEqualTo(user.getUsername())
                .andPasswordEqualTo(user.getPassword());
        List<User> userList = searchByExample(example);
        if (userList.isEmpty()) {
            throw new UserPasswordNotMatchException(user.getUsername(), user.getPassword());
        } else if (userList.size() != 1) {
            throw new ServiceException();
        }
        UserLoginVO userLoginVO = updateUserLoginRecord(userList.get(0).getUuid(), "-");
        tokenService.createToken(userLoginVO);
        return userLoginVO;
    }

    // TODO: check verifyCode
    @Override
    public UserLoginVO loginByPhone(UserLoginDTO user) {
        UserExample example = new UserExample();
        example.createCriteria().andPhoneEqualTo(user.getPhone());
        List<User> userList = searchByExample(example);
        if (userList.isEmpty()) {
            throw new UserPasswordNotMatchException(user.getPhone(), user.getPassword());
        } else if (userList.size() != 1) {
            throw new ServiceException();
        }
        UserLoginVO userLoginVO = updateUserLoginRecord(userList.get(0).getUuid(), "-");
        tokenService.createToken(userLoginVO);
        return userLoginVO;
    }

    @Override
    public UserLoginVO loginByEntity(String entityUuid) {
        Role entityAdminRole = roleServiceImpl.getRoleByNameKey(
                Collections.singletonList(ENTITY_ADMIN.name())).get(0);
        UserExample example = new UserExample();
        example.createCriteria().andEntityUuidEqualTo(entityUuid)
                .andUserRoleUuidEqualTo(entityAdminRole.getUuid());
        List<User> userList = searchByExample(example);
        if (userList.isEmpty()) {
            throw new ParametersException("entityUuid", entityUuid);
        } else if (userList.size() != 1) {
            throw new ServiceException();
        }
        UserLoginVO userLoginVO = updateUserLoginRecord(userList.get(0).getUuid(), "-");
        tokenService.createToken(userLoginVO);
        return userLoginVO;
    }

    @Override
    public List<User> searchByExample(UserExample example) {
        return userMapper.selectByExample(example);
    }

    @Override
    public UserLoginVO updateUserLoginRecord(String uuid, String ip) {
        int updateSize = userMapper.updateByPrimaryKeySelective(
                new User().withUuid(uuid).withLoginDate(new Date()).withLoginIp(ip));
        if (updateSize != 1) throw new ServiceException();
        return userDao.getUserLoginVOByUuid(uuid);
    }

    @Override
    public UserLoginVO changeUserRole2EntityAdmin(String userUuid, String entityUuid) {
        UserLoginVO ori = userDao.getUserLoginVOByUuid(userUuid);
        if (ori == null) throw new ParametersException("userUuid", userUuid);
        if (ori.getEntityInfo() != null && entityUuid.equals(ori.getEntityInfo().getUuid())) {
            throw new ParametersException("entityUuid", entityUuid);
        }
        List<String> roleNameList = Arrays.asList(ENTITY_ADMIN.name(), ENTITY_USER.name(), GUEST_USER.name());
        List<Role> roleList = roleServiceImpl.getRoleByNameKey(roleNameList);
        Role entityAdmin = new Role();
        for (Role role : roleList) {
            if (ENTITY_ADMIN.name().equals(role.getRoleNameKey())) {
                if (role.getUuid().equals(ori.getUserInfo().getUserRoleUuid())) {
                    throw new NotPermissionException(role.getRoleNameVal() + " can not add entity ");
                }
                BeanUtils.copyProperties(role, entityAdmin);
            }
        }
        User updateVal = new User().withUuid(userUuid).withUserRoleUuid(entityAdmin.getUuid()).withEntityUuid(entityUuid);
        int updateSize = userMapper.updateByPrimaryKeySelective(updateVal);
        if (updateSize != 1) throw new ParametersException("userUuid + entityUuid", userUuid + " + " + entityUuid);
        return userDao.getUserLoginVOByUuid(userUuid);
    }

    public User getSysAdmin() {
        return userDao.getSysAdmin();
    }

    public User getByUsername(String username) {
        UserExample example = new UserExample();
        example.createCriteria().andUsernameEqualTo(username.trim());
        List<User> userList = userMapper.selectByExample(example);
        if (userList.isEmpty()) return null;
        if (userList.size() > 1) throw new ServiceException();
        return userList.get(0);
    }

    public User getByPhone(String phone) {
        UserExample example = new UserExample();
        example.createCriteria().andPhoneEqualTo(phone.trim());
        List<User> userList = userMapper.selectByExample(example);
        if (userList.isEmpty()) return null;
        if (userList.size() > 1) throw new ServiceException();
        return userList.get(0);
    }
}
