package com.jmfes.digitalpen;

import java.io.Serializable;

/* loaded from: classes.dex */
public class PdfFileBean implements Serializable {
    String name;
    String type;
    String uploadTime;
    String url;

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public String getUploadTime() {
        return this.uploadTime;
    }

    public String getUrl() {
        return this.url;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUploadTime(String str) {
        this.uploadTime = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
