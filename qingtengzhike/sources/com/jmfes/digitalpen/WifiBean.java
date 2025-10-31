package com.jmfes.digitalpen;

import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class WifiBean implements Serializable, Comparable<WifiBean> {
    Integer index;
    int level;
    String password;
    String ssid;

    @Override // java.lang.Comparable
    public int compareTo(WifiBean wifiBean) {
        return getLevel() > wifiBean.getLevel() ? -1 : 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.ssid, ((WifiBean) obj).ssid);
    }

    public Integer getIndex() {
        return this.index;
    }

    public int getLevel() {
        return this.level;
    }

    public String getPassword() {
        return this.password;
    }

    public String getSsid() {
        return this.ssid;
    }

    public int hashCode() {
        if (getSsid() != null) {
            return getSsid().hashCode();
        }
        return 0;
    }

    public void setIndex(Integer num) {
        this.index = num;
    }

    public void setLevel(int i6) {
        this.level = i6;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }
}
