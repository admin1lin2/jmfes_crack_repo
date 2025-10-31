package com.jmfes.digitalpen;

import java.io.Serializable;

/* loaded from: classes.dex */
public class CounselBean implements Serializable, Comparable<CounselBean> {
    String counsel;
    String counselFr;
    String counselFrName;
    String counselTo;
    String counselToName;
    long createtime;

    /* renamed from: id */
    Integer f9692id;
    Integer index;
    Integer pid;
    String state;
    long updatetime;

    @Override // java.lang.Comparable
    public int compareTo(CounselBean counselBean) {
        return getIndex().intValue() > counselBean.getIndex().intValue() ? -1 : 1;
    }

    public String getCounsel() {
        return this.counsel;
    }

    public String getCounselFr() {
        return this.counselFr;
    }

    public String getCounselFrName() {
        return this.counselFrName;
    }

    public String getCounselTo() {
        return this.counselTo;
    }

    public String getCounselToName() {
        return this.counselToName;
    }

    public long getCreatetime() {
        return this.createtime;
    }

    public Integer getId() {
        return this.f9692id;
    }

    public Integer getIndex() {
        return this.index;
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

    public void setCounsel(String str) {
        this.counsel = str;
    }

    public void setCounselFr(String str) {
        this.counselFr = str;
    }

    public void setCounselFrName(String str) {
        this.counselFrName = str;
    }

    public void setCounselTo(String str) {
        this.counselTo = str;
    }

    public void setCounselToName(String str) {
        this.counselToName = str;
    }

    public void setCreatetime(long j6) {
        this.createtime = j6;
    }

    public void setId(Integer num) {
        this.f9692id = num;
    }

    public void setIndex(Integer num) {
        this.index = num;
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
