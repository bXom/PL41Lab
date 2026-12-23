package com.bxom.pl41utils.models.vo;

import com.bxom.pl41utils.models.Entity;
import com.bxom.pl41utils.models.User;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

@Data
public class UserLoginVO implements Serializable {
    private String accessToken;
    private long expiresIn;
    private UserVO userInfo;
    private EntityVO entityInfo;

    public UserLoginVO withAccessToken(String accessToken) {
        this.setAccessToken(accessToken);
        return this;
    }

    public UserLoginVO withExpiresIn(long expiresIn) {
        this.setExpiresIn(expiresIn);
        return this;
    }

    public UserLoginVO withEntityVO(EntityVO entityInfo) {
        this.setEntityInfo(entityInfo);
        return this;
    }

    public UserLoginVO withEntity(Entity entityInfo) {
        if (entityInfo == null) return this;
        EntityVO vo = new EntityVO();
        BeanUtils.copyProperties(entityInfo, vo);
        this.setEntityInfo(vo);
        return this;
    }

    public Entity toEntity() {
        if (this.entityInfo == null) return null;
        Entity entity = new Entity();
        BeanUtils.copyProperties(this.entityInfo, entity);
        return entity;
    }

    public UserLoginVO withUserVO(UserVO userInfo) {
        this.setUserInfo(userInfo);
        return this;
    }

    public UserLoginVO withUser(User userInfo) {
        if (userInfo == null) return this;
        UserVO vo = new UserVO();
        BeanUtils.copyProperties(userInfo, vo);
        this.setUserInfo(vo);
        return this;
    }

    public User toUser() {
        if (this.userInfo == null) return null;
        User user = new User();
        BeanUtils.copyProperties(this.userInfo, user);
        return user;
    }
}
