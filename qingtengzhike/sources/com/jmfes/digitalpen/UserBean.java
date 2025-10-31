package com.jmfes.digitalpen;

import java.io.Serializable;

/* loaded from: classes.dex */
public class UserBean implements Serializable, Comparable<UserBean> {
    long createtime;

    /* renamed from: id */
    long f10851id;
    long updatetime;
    Integer orgid = -1;
    String account = "";
    String nickname = "未登录";
    String classname = "";
    String grade = "";
    String avatar = "";
    String blePenMac = "";

    @Override // java.lang.Comparable
    public int compareTo(UserBean userBean) {
        return getCreatetime() >= userBean.getCreatetime() ? -1 : 1;
    }

    public String getAccount() {
        return this.account;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getBlePenMac() {
        return this.blePenMac;
    }

    public String getClassname() {
        return this.classname;
    }

    public long getCreatetime() {
        return this.createtime;
    }

    public String getGrade() {
        return this.grade;
    }

    public long getId() {
        return this.f10851id;
    }

    public String getNickname() {
        return this.nickname;
    }

    public Integer getOrgid() {
        return this.orgid;
    }

    public long getUpdatetime() {
        return this.updatetime;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBlePenMac(String str) {
        this.blePenMac = str;
    }

    public void setClassname(String str) {
        this.classname = str;
    }

    public void setCreatetime(long j6) {
        this.createtime = j6;
    }

    public void setGrade(String str) {
        this.grade = str;
    }

    public void setId(long j6) {
        this.f10851id = j6;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setOrgid(Integer num) {
        this.orgid = num;
    }

    public void setUpdatetime(long j6) {
        this.updatetime = j6;
    }
}
