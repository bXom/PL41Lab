package com.bxom.pl41utils.models;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class VerifyCode implements Serializable {

    private String applier;

    private String verifyCode;

    private Date createTime;

    private long expiresIn;

    private static final long serialVersionUID = 1L;

    public VerifyCode withApplier(String applier) {
        this.applier = applier;
        return this;
    }

    public VerifyCode withVerifyCode(String verifyCode) {
        this.verifyCode = verifyCode;
        return this;
    }

    public VerifyCode withCreateTime(Date createTime) {
        this.createTime = createTime;
        return this;
    }

    public VerifyCode withExpireIn(long expiresIn) {
        this.expiresIn = expiresIn;
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", applier=").append(applier);
        sb.append(", verifyCode=").append(verifyCode);
        sb.append(", createTime=").append(createTime);
        sb.append(", expiresIn=").append(expiresIn);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}
