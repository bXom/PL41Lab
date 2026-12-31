package com.bxom.pl41mysqlservice.service;

import com.bxom.pl41mysqlservice.mapper.EntityMapper;
import com.bxom.pl41mysqlservice.mapper.UserMapper;
import com.bxom.pl41mysqlservice.module.*;
import com.bxom.pl41utils.exception.ParametersException;
import com.bxom.pl41utils.exception.ServiceException;
import com.bxom.pl41utils.exception.entity.EntityCodeExistException;
import com.bxom.pl41utils.exception.entity.EntityNameExistException;
import com.bxom.pl41utils.exception.user.UserNameExistException;
import com.bxom.pl41utils.exception.user.UserPhoneExistException;
import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityLoginDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import com.bxom.pl41utils.tools.uuid.IdTools;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

import static com.bxom.pl41utils.enums.UserRoleNameKey.ENTITY_ADMIN;

@Service
@RequiredArgsConstructor
public class EntityServiceImpl implements EntityServiceInter {
    private final EntityMapper entityMapper;
    private final UserMapper userMapper;
    private final UserServiceImpl userServiceImpl;
    private final RoleServiceImpl roleServiceImpl;

    @Override
    @Transactional
    public User entityRegisterUser(EntityRegisterUserDTO user) {
        if (userServiceImpl.getByUsername(user.getUsername()) != null) {
            throw new UserNameExistException(user.getUsername().trim());
        }
        if (userServiceImpl.getByPhone(user.getEntityPhone()) != null) {
            throw new UserPhoneExistException(user.getEntityPhone().trim());
        }
        if (getByEntityName(user.getEntityName()) != null) {
            throw new EntityNameExistException(user.getEntityName().trim());
        }
        if (getByEntityCode(user.getEntityCode()) != null) {
            throw new EntityCodeExistException(user.getEntityCode().trim());
        }
        // init info
        User sysAdmin = userServiceImpl.getSysAdmin();
        Entity insertEntity = user.toEntity(Entity.class).withUuid(IdTools.simpleUUID())
                .withCreateBy(sysAdmin.getUuid()).withUpdateBy(sysAdmin.getUuid());
        Role entityAdmin = roleServiceImpl.getRoleByNameKey(
                Collections.singletonList(ENTITY_ADMIN.name())).get(0);
        User insertUser = user.toUser(User.class).withUuid(IdTools.simpleUUID())
                .withPhone(insertEntity.getPhone()).withNickname(insertEntity.getName())
                .withUserRoleUuid(entityAdmin.getUuid()).withEntityUuid(insertEntity.getUuid())
                .withCreateBy(sysAdmin.getUuid()).withUpdateBy(sysAdmin.getUuid());
        int insertEntitySize = entityMapper.insertSelective(insertEntity);
        if (insertEntitySize != 1) throw new ServiceException();
        int insertUserSize = userMapper.insertSelective(insertUser);
        if (insertUserSize != 1) throw new ServiceException();
        return userMapper.selectByPrimaryKey(insertUser.getUuid());
    }

    @Override
    @Transactional
    public Entity addEntityByGuestUser(EntityInsertDTO entity, UserLoginVO userInfo) {
        if (getByEntityName(entity.getName()) != null) {
            throw new EntityNameExistException(entity.getName().trim());
        }
        if (getByEntityCode(entity.getCode()) != null) {
            throw new EntityCodeExistException(entity.getCode().trim());
        }
        User sysAdmin = userServiceImpl.getSysAdmin();
        Entity insertVal = entity.toEntity(Entity.class).withUuid(IdTools.simpleUUID())
                .withCreateBy(sysAdmin.getUuid()).withUpdateBy(sysAdmin.getUuid());
        int insertEntitySize = entityMapper.insertSelective(insertVal);
        if (insertEntitySize != 1) throw new ServiceException();
        userServiceImpl.changeUserRole2EntityAdmin(userInfo.getUserInfo().getUuid(), insertVal.getUuid());
        return entityMapper.selectByPrimaryKey(insertVal.getUuid());
    }

    @Override
    public Entity searchEntityByApplier(EntityLoginDTO entity) {
        if (entity.getCode() != null) return getByEntityCode(entity.getCode());
        else if (entity.getPhone() != null) return getByPhone(entity.getPhone());
        else if (entity.getEmail() != null) return getByEmail(entity.getEmail());
        else throw new ParametersException("entity", entity.toString());
    }

    @Override
    public UserLoginVO login(EntityLoginDTO entity) {
        Entity entityInfo;
        if (entity.getCode() != null) entityInfo = getByEntityCode(entity.getCode());
        else if (entity.getPhone() != null) entityInfo = getByPhone(entity.getPhone());
        else if (entity.getEmail() != null) entityInfo = getByEmail(entity.getEmail());
        else throw new ParametersException("entity", entity.toString());
        return userServiceImpl.loginByEntity(entityInfo.getUuid());
    }

    public Entity getByEntityName(String entityName) {
        EntityExample example = new EntityExample();
        example.createCriteria().andNameEqualTo(entityName.trim());
        List<Entity> entityList = entityMapper.selectByExample(example);
        if (entityList.isEmpty()) return null;
        if (entityList.size() > 1) throw new ServiceException();
        return entityList.get(0);
    }

    public Entity getByEntityCode(String entityCode) {
        EntityExample example = new EntityExample();
        example.createCriteria().andCodeEqualTo(entityCode.trim());
        return getByExample(example);
    }

    public Entity getByPhone(String phone) {
        EntityExample example = new EntityExample();
        example.createCriteria().andPhoneEqualTo(phone.trim());
        return getByExample(example);
    }

    public Entity getByEmail(String email) {
        EntityExample example = new EntityExample();
        example.createCriteria().andCodeEqualTo(email.trim());
        return getByExample(example);
    }

    private Entity getByExample(EntityExample example) {
        List<Entity> entityList = entityMapper.selectByExample(example);
        if (entityList.isEmpty()) return null;
        if (entityList.size() > 1) throw new ServiceException();
        return entityList.get(0);
    }
}
