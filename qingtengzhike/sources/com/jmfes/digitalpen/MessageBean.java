package com.jmfes.digitalpen;

import java.io.Serializable;

/* loaded from: classes.dex */
public class MessageBean implements Serializable, Comparable<MessageBean> {
    long createtime;

    /* renamed from: id */
    Integer f10342id;
    Integer index;
    String message;
    String messageFr;
    String messageFrName;
    String messageTo;
    String messageToName;
    Integer pid;
    String state;
    long updatetime;

    @Override // java.lang.Comparable
    public int compareTo(MessageBean messageBean) {
        return getId().intValue() > messageBean.getId().intValue() ? -1 : 1;
    }

    public long getCreatetime() {
        return this.createtime;
    }

    public Integer getId() {
        return this.f10342id;
    }

    public Integer getIndex() {
        return this.index;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMessageFr() {
        return this.messageFr;
    }

    public String getMessageFrName() {
        return this.messageFrName;
    }

    public String getMessageTo() {
        return this.messageTo;
    }

    public String getMessageToName() {
        return this.messageToName;
    }

    public Integer getPid() {
        return this.pid;
    }

    public String getState() {
        return this.state;
    }

    public long getUpdatetime() {
        return this.updatetime;
    }

    public void setCreatetime(long j6) {
        this.createtime = j6;
    }

    public void setId(Integer num) {
        this.f10342id = num;
    }

    public void setIndex(Integer num) {
        this.index = num;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setMessageFr(String str) {
        this.messageFr = str;
    }

    public void setMessageFrName(String str) {
        this.messageFrName = str;
    }

    public void setMessageTo(String str) {
        this.messageTo = str;
    }

    public void setMessageToName(String str) {
        this.messageToName = str;
    }

    public void setPid(Integer num) {
        this.pid = num;
    }

    public void setState(String str) {
        this.state = str;
    }

    public void setUpdatetime(long j6) {
        this.updatetime = j6;
    }
}
