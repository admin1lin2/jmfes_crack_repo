package com.jmfes.digitalpen;

import java.io.Serializable;

/* loaded from: classes.dex */
public class DocumentBean implements Serializable, Comparable<DocumentBean> {
    Integer counts;
    Integer course_id;
    String desc;
    String files;
    String gradename;
    Integer index;
    String maincode;
    String name;
    String state;
    String subjectname;
    String teachername;

    @Override // java.lang.Comparable
    public int compareTo(DocumentBean documentBean) {
        return getIndex().intValue() <= documentBean.getIndex().intValue() ? -1 : 1;
    }

    public Integer getCounts() {
        return this.counts;
    }

    public Integer getCourse_id() {
        return this.course_id;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getFiles() {
        return this.files;
    }

    public String getGradename() {
        return this.gradename;
    }

    public Integer getIndex() {
        return this.index;
    }

    public String getMaincode() {
        return this.maincode;
    }

    public String getName() {
        return this.name;
    }

    public String getState() {
        return this.state;
    }

    public String getSubjectname() {
        return this.subjectname;
    }

    public String getTeachername() {
        return this.teachername;
    }

    public void setCounts(Integer num) {
        this.counts = num;
    }

    public void setCourse_id(Integer num) {
        this.course_id = num;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setFiles(String str) {
        this.files = str;
    }

    public void setGradename(String str) {
        this.gradename = str;
    }

    public void setIndex(Integer num) {
        this.index = num;
    }

    public void setMaincode(String str) {
        this.maincode = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setState(String str) {
        this.state = str;
    }

    public void setSubjectname(String str) {
        this.subjectname = str;
    }

    public void setTeachername(String str) {
        this.teachername = str;
    }
}
