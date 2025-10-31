package com.jmfes.digitalpen;

import java.io.Serializable;

/* loaded from: classes.dex */
public class StrokeBean implements Serializable, Comparable<StrokeBean> {
    long createtime;
    String save_strokes;
    String username;

    @Override // java.lang.Comparable
    public int compareTo(StrokeBean strokeBean) {
        return getCreatetime() >= strokeBean.getCreatetime() ? -1 : 1;
    }

    public long getCreatetime() {
        return this.createtime;
    }

    public String getSave_strokes() {
        return this.save_strokes;
    }

    public String getUsername() {
        return this.username;
    }

    public void setCreatetime(long j6) {
        this.createtime = j6;
    }

    public void setSave_strokes(String str) {
        this.save_strokes = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
